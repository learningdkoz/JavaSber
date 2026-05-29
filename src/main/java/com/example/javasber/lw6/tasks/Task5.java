package com.example.javasber.lw6.tasks;

import java.util.Random;
import java.util.concurrent.*;

// Задание 5. Параллельный поиск максимума в массиве.
// Потоков — по числу ядер процессора.
public class Task5 {
    public static void main(String[] args) throws Exception {
        int n = 1_000_000;
        int[] arr = new int[n];
        Random r = new Random(42);
        for (int i = 0; i < n; i++) arr[i] = r.nextInt();

        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(cores);
        int chunk = (n + cores - 1) / cores;

        Future<Integer>[] futures = new Future[cores];
        long t0 = System.nanoTime();
        for (int c = 0; c < cores; c++) {
            int from = c * chunk;
            int to = Math.min(n, from + chunk);
            futures[c] = pool.submit(() -> {
                int max = Integer.MIN_VALUE;
                for (int i = from; i < to; i++) if (arr[i] > max) max = arr[i];
                return max;
            });
        }
        int globalMax = Integer.MIN_VALUE;
        for (Future<Integer> f : futures) globalMax = Math.max(globalMax, f.get());
        long t1 = System.nanoTime();
        pool.shutdown();

        long t2 = System.nanoTime();
        int single = Integer.MIN_VALUE;
        for (int v : arr) if (v > single) single = v;
        long t3 = System.nanoTime();

        System.out.println("Ядер: " + cores + ", N=" + n);
        System.out.println("Параллельный максимум: " + globalMax + "  (" + (t1 - t0) / 1_000_000 + " мс)");
        System.out.println("Однопоточный максимум: " + single + "  (" + (t3 - t2) / 1_000_000 + " мс)");
    }
}
