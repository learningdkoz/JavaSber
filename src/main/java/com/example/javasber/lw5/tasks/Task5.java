package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// Задание 5. Список строк + подстрока → строки, содержащие подстроку.
// Подстрока читается из stdin (одна строка). Если ввода нет — используется "ja".
public class Task5 {
    static List<String> containing(List<String> in, String sub) {
        return in.stream().filter(s -> s.contains(sub)).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String sub = s.hasNextLine() ? s.nextLine().trim() : "ja";
        if (sub.isEmpty()) sub = "ja";

        List<String> src = List.of("java", "kotlin", "javascript", "python", "scala", "jakarta");
        System.out.println("Поиск подстроки: \"" + sub + "\"");
        System.out.println("Исходный: " + src);
        System.out.println("Найдено:  " + containing(src, sub));
    }
}
