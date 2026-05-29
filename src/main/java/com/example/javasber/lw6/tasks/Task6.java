package com.example.javasber.lw6.tasks;

import java.util.Random;
import java.util.concurrent.*;

// Задание 6. Параллельная сумма массива (потоков = ядер).
public class Task6 {
    public static void main(String[] args) throws Exception {
        int n = 1_000_000;
        int[] arr = new int[n];
        Random r = new Random(7);
        for (int i = 0; i < n; i++) arr[i] = r.nextInt(100);

        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(cores);
        int chunk = (n + cores - 1) / cores;

        Future<Long>[] futures = new Future[cores];
        long t0 = System.nanoTime();
        for (int c = 0; c < cores; c++) {
            int from = c * chunk;
            int to = Math.min(n, from + chunk);
            futures[c] = pool.submit(() -> {
                long s = 0;
                for (int i = from; i < to; i++) s += arr[i];
                return s;
            });
        }
        long parallel = 0;
        for (Future<Long> f : futures) parallel += f.get();
        long t1 = System.nanoTime();
        pool.shutdown();

        long t2 = System.nanoTime();
        long single = 0;
        for (int v : arr) single += v;
        long t3 = System.nanoTime();

        System.out.println("Ядер: " + cores + ", N=" + n);
        System.out.println("Параллельная сумма: " + parallel + "  (" + (t1 - t0) / 1_000_000 + " мс)");
        System.out.println("Однопоточная сумма: " + single + "  (" + (t3 - t2) / 1_000_000 + " мс)");
    }
}
