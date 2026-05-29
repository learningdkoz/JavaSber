package com.example.javasber.lw4.tasks;

import java.util.Scanner;

// Задание 1. Среднее значение среди положительных элементов массива int.
// Ошибки: ввод строки вместо числа; несоответствие числового типа; нет положительных.
// На стандартном вводе: первая строка — массив через пробел, например "3 -1 7 -4 abc 2"
public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите элементы массива через пробел:");
        String line = in.hasNextLine() ? in.nextLine() : "";
        if (line.isBlank()) {
            System.out.println("Пустой ввод");
            return;
        }
        String[] parts = line.trim().split("\\s+");
        int[] arr = new int[parts.length];
        int valid = 0;
        for (String p : parts) {
            try {
                arr[valid++] = Integer.parseInt(p);
            } catch (NumberFormatException e) {
                System.out.println("Пропуск нечислового токена: \"" + p + "\"");
                valid--;
            } catch (Exception e) {
                System.out.println("Неожиданная ошибка: " + e);
                valid--;
            }
        }

        try {
            long sum = 0;
            int count = 0;
            for (int i = 0; i < valid; i++) {
                if (arr[i] > 0) { sum += arr[i]; count++; }
            }
            if (count == 0) throw new ArithmeticException("Положительные элементы отсутствуют");
            double avg = sum / (double) count;
            System.out.println("Положительных: " + count + ", среднее = " + avg);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            System.out.println("Готово.");
        }
    }
}
