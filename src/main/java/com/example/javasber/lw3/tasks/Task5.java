package com.example.javasber.lw3.tasks;

import java.util.*;
import java.util.stream.Collectors;

// Задание 5. HashMap<Integer, String>: поиск, фильтрация, перемножение ключей
public class Task5 {

    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(0,  "zero");
        map.put(1,  "one");
        map.put(2,  "two");
        map.put(3,  "three");
        map.put(4,  "four");
        map.put(5,  "five");
        map.put(6,  "six");
        map.put(7,  "seven");
        map.put(8,  "eight");
        map.put(9,  "nine");

        System.out.println("=== Исходная HashMap ===");
        new TreeMap<>(map).forEach((k, v) -> System.out.println("  " + k + " -> " + v));

        // 1. Найти строки, у которых ключ > 5
        System.out.println("\n=== Строки с ключом > 5 ===");
        map.entrySet().stream()
                .filter(e -> e.getKey() > 5)
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println("  " + e.getKey() + " -> " + e.getValue()));

        // 2. Вывести строки через запятую у записей, где ключ чётный (key % 2 == 0)
        System.out.println("\n=== Значения при чётных ключах (через запятую) ===");
        String evenValues = map.entrySet().stream()
                .filter(e -> e.getKey() % 2 == 0)
                .sorted(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .collect(Collectors.joining(", "));
        System.out.println("  " + evenValues);

        // 3. Перемножить все ключи, у которых длина строки > 5
        System.out.println("\n=== Произведение ключей, где длина строки > 5 ===");
        long product = map.entrySet().stream()
                .filter(e -> e.getValue().length() > 5)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
        System.out.println("  Произведение = " + product);
        map.entrySet().stream()
                .filter(e -> e.getValue().length() > 5)
                .forEach(e -> System.out.println("  ключ=" + e.getKey() + ", строка=\"" + e.getValue() + "\" (длина=" + e.getValue().length() + ")"));
    }
}
