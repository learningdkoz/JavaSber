package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.stream.Collectors;

// Задание 3. Список строк → строки, начинающиеся с заглавной буквы.
public class Task3 {
    static List<String> startsWithUpper(List<String> in) {
        return in.stream()
                .filter(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> src = List.of("Java", "stream", "API", "lambda", "Filter", "map");
        System.out.println("Исходный: " + src);
        System.out.println("С заглавной: " + startsWithUpper(src));
    }
}
