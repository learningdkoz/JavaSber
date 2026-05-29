package com.example.javasber.lw3.tasks;

import java.util.*;

// Раздел 6. Сравнение производительности ArrayList и LinkedList (1 000 000 элементов)
public class CollectionBenchmark {

    static final int N = 1_000_000;

    static long measure(Runnable action) {
        long start = System.currentTimeMillis();
        action.run();
        return System.currentTimeMillis() - start;
    }

    public static void main(String[] args) {
        List<Integer> al = new ArrayList<>();
        List<Integer> ll = new LinkedList<>();

        // Заполняем начальными данными
        for (int i = 0; i < N; i++) { al.add(i); ll.add(i); }

        System.out.printf("%-50s %12s %12s%n", "Операция", "ArrayList", "LinkedList");
        System.out.println("-".repeat(76));

        // Добавление в конец
        List<Integer> al2 = new ArrayList<>(), ll2 = new LinkedList<>();
        long tAL = measure(() -> { for (int i = 0; i < N; i++) al2.add(i); });
        long tLL = measure(() -> { for (int i = 0; i < N; i++) ll2.add(i); });
        System.out.printf("%-50s %11d мс %11d мс%n", "add (в конец, N=" + N + ")", tAL, tLL);

        // Добавление в начало
        List<Integer> al3 = new ArrayList<>(), ll3 = new LinkedList<>();
        int small = N / 100;
        long tAL3 = measure(() -> { for (int i = 0; i < small; i++) al3.add(0, i); });
        long tLL3 = measure(() -> { for (int i = 0; i < small; i++) ll3.add(0, i); });
        System.out.printf("%-50s %11d мс %11d мс%n", "add(0, v) в начало (N=" + small + ")", tAL3, tLL3);

        // Добавление в середину
        List<Integer> al4 = new ArrayList<>(), ll4 = new LinkedList<>();
        long tAL4 = measure(() -> { for (int i = 0; i < small; i++) al4.add(al4.size() / 2, i); });
        long tLL4 = measure(() -> { for (int i = 0; i < small; i++) ll4.add(ll4.size() / 2, i); });
        System.out.printf("%-50s %11d мс %11d мс%n", "add(mid, v) в середину (N=" + small + ")", tAL4, tLL4);

        // Удаление из начала
        long tAL5 = measure(() -> { for (int i = 0; i < small && !al.isEmpty(); i++) al.remove(0); });
        long tLL5 = measure(() -> { for (int i = 0; i < small && !ll.isEmpty(); i++) ll.remove(0); });
        System.out.printf("%-50s %11d мс %11d мс%n", "remove(0) из начала (N=" + small + ")", tAL5, tLL5);

        // Удаление из конца
        long tAL6 = measure(() -> { for (int i = 0; i < small && !al.isEmpty(); i++) al.remove(al.size() - 1); });
        long tLL6 = measure(() -> { for (int i = 0; i < small && !ll.isEmpty(); i++) ((LinkedList<Integer>) ll).removeLast(); });
        System.out.printf("%-50s %11d мс %11d мс%n", "removeLast из конца (N=" + small + ")", tAL6, tLL6);

        // Удаление из середины
        long tAL7 = measure(() -> { for (int i = 0; i < small && !al.isEmpty(); i++) al.remove(al.size() / 2); });
        long tLL7 = measure(() -> { for (int i = 0; i < small && !ll.isEmpty(); i++) ll.remove(ll.size() / 2); });
        System.out.printf("%-50s %11d мс %11d мс%n", "remove(mid) из середины (N=" + small + ")", tAL7, tLL7);

        // Получение по индексу
        long tAL8 = measure(() -> { for (int i = 0; i < N; i++) al2.get(i % al2.size()); });
        long tLL8 = measure(() -> { for (int i = 0; i < small; i++) ll2.get(i % ll2.size()); });
        System.out.printf("%-50s %11d мс %11d мс%n", "get(i) по индексу (N=" + N + "/" + small + ")", tAL8, tLL8);

        System.out.println();
        System.out.println("Итог:");
        System.out.println("  ArrayList: быстр при случайном доступе по индексу (O(1)),");
        System.out.println("             медленнее при вставке/удалении в начале (O(n) со сдвигом).");
        System.out.println("  LinkedList: быстр при вставке/удалении в начале (O(1)),");
        System.out.println("             медленнее при доступе по индексу (O(n) обход).");
    }
}
