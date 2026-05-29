package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// Задание 10. Список int + порог → числа меньше порога.
// stdin: одно число — порог, по умолчанию 5.
public class Task10 {
    static List<Integer> lessThan(List<Integer> in, int n) {
        return in.stream().filter(x -> x < n).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.hasNextInt() ? s.nextInt() : 5;

        List<Integer> src = List.of(1, 4, 5, 6, 8, 11, 12);
        System.out.println("Порог: < " + n);
        System.out.println("Исходный: " + src);
        System.out.println("Меньше:   " + lessThan(src, n));
    }
}
