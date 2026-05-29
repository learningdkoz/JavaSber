package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// Задание 7. Список строк + порог → строки длиннее порога.
// stdin: одно число — порог, по умолчанию 4.
public class Task7 {
    static List<String> longerThan(List<String> in, int n) {
        return in.stream().filter(s -> s.length() > n).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.hasNextInt() ? s.nextInt() : 4;

        List<String> src = List.of("go", "java", "kotlin", "javascript", "ml", "rust");
        System.out.println("Порог: > " + n);
        System.out.println("Исходный: " + src);
        System.out.println("Длиннее:  " + longerThan(src, n));
    }
}
