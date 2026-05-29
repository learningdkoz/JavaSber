package com.example.javasber.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;

@Service
public class TaskRunner {

    private final ExecutorService pool = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "task-runner");
        t.setDaemon(true);
        return t;
    });

    private final Object globalLock = new Object();

    @Value("${javasber.run-timeout-ms:15000}")
    private long timeoutMs;

    public RunResult run(TaskMeta meta, String stdin) {
        if (meta == null) return new RunResult(false, "Задача не найдена", 0, false);
        long start = System.currentTimeMillis();
        synchronized (globalLock) {
            PrintStream savedOut = System.out;
            PrintStream savedErr = System.err;
            InputStream savedIn = System.in;
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PrintStream captured = new PrintStream(baos, true, StandardCharsets.UTF_8);
            byte[] inBytes = (stdin == null ? "" : stdin).getBytes(StandardCharsets.UTF_8);
            System.setOut(captured);
            System.setErr(captured);
            System.setIn(new ByteArrayInputStream(inBytes));

            Future<Throwable> fut = pool.submit(() -> {
                try {
                    Class<?> cls = Class.forName(meta.className());
                    Method m = cls.getDeclaredMethod("main", String[].class);
                    m.invoke(null, (Object) new String[0]);
                    return null;
                } catch (InvocationTargetException ite) {
                    return ite.getTargetException();
                } catch (Throwable t) {
                    return t;
                }
            });

            boolean timedOut = false;
            Throwable error = null;
            try {
                error = fut.get(timeoutMs, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                fut.cancel(true);
                timedOut = true;
            } catch (Exception e) {
                error = e;
            } finally {
                captured.flush();
                System.setOut(savedOut);
                System.setErr(savedErr);
                System.setIn(savedIn);
            }

            String output = baos.toString(StandardCharsets.UTF_8);
            if (timedOut) {
                output += "\n\n[превышено время выполнения " + timeoutMs + " мс]";
                return new RunResult(false, output, System.currentTimeMillis() - start, true);
            }
            if (error != null) {
                StringWriter sw = new StringWriter();
                error.printStackTrace(new PrintWriter(sw));
                output += "\n\n[исключение: " + error.getClass().getSimpleName() +
                        (error.getMessage() != null ? ": " + error.getMessage() : "") + "]\n" + sw;
                return new RunResult(false, output, System.currentTimeMillis() - start, false);
            }
            return new RunResult(true, output, System.currentTimeMillis() - start, false);
        }
    }

    public record RunResult(boolean ok, String output, long durationMs, boolean timedOut) {}
}
