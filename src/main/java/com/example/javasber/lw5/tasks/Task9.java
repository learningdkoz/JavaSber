package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.stream.Collectors;

// Задание 9. Список строк → строки, содержащие только буквы (без цифр и символов).
public class Task9 {
    static List<String> onlyLetters(List<String> in) {
        return in.stream().filter(s -> s.matches("\\p{L}+")).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> src = List.of("java", "java17", "hello", "1234", "code-22", "русский", "с++");
        System.out.println("Исходный: " + src);
        System.out.println("Только буквы: " + onlyLetters(src));
    }
}
