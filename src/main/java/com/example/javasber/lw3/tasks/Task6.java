package com.example.javasber.lw3.tasks;

import java.util.*;

// Задание 6. Задача Иосифа Флавия: ArrayList vs LinkedList
public class Task6 {

    static int josephus(List<Integer> people) {
        int idx = 0;
        while (people.size() > 1) {
            idx = (idx + 1) % people.size();
            people.remove(idx);
            if (idx == people.size()) idx = 0;
        }
        return people.get(0);
    }

    static long benchmark(int n, List<Integer> list) {
        list.clear();
        for (int i = 1; i <= n; i++) list.add(i);
        long start = System.nanoTime();
        josephus(list);
        return System.nanoTime() - start;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("N = " + n + " человек");

        List<Integer> al = new ArrayList<>();
        for (int i = 1; i <= n; i++) al.add(i);
        System.out.println("Победитель (ArrayList):   " + josephus(al));

        List<Integer> ll = new LinkedList<>();
        for (int i = 1; i <= n; i++) ll.add(i);
        System.out.println("Победитель (LinkedList):  " + josephus(ll));

        // Замер производительности на большом N
        System.out.println("\n--- Замер производительности (N=10 000) ---");
        int bigN = 10_000;
        long timeAL = benchmark(bigN, new ArrayList<>());
        long timeLL = benchmark(bigN, new LinkedList<>());
        System.out.printf("ArrayList:  %,d нс%n", timeAL);
        System.out.printf("LinkedList: %,d нс%n", timeLL);
        System.out.println();
        System.out.println("Вывод: ArrayList быстрее для задачи Иосифа, так как удаление по");
        System.out.println("индексу в ArrayList — O(n) со сдвигом в памяти (хорошая локальность кэша),");
        System.out.println("а LinkedList имеет накладные расходы на разыменование указателей.");
    }
}
