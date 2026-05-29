package com.example.javasber.lw4.tasks;

import java.util.Scanner;

// Задание 3. Сумма byte-элементов массива.
// Ошибки: ввод строки вместо числа; выход значения или суммы за диапазон byte.
public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите элементы массива (byte) через пробел:");
        String line = in.hasNextLine() ? in.nextLine() : "";
        if (line.isBlank()) {
            System.out.println("Пустой ввод");
            return;
        }
        String[] parts = line.trim().split("\\s+");
        byte[] arr = new byte[parts.length];
        int valid = 0;
        for (String p : parts) {
            try {
                int v = Integer.parseInt(p);
                if (v < Byte.MIN_VALUE || v > Byte.MAX_VALUE) {
                    throw new ArithmeticException("значение " + v + " вне [-128;127]");
                }
                arr[valid++] = (byte) v;
            } catch (NumberFormatException e) {
                System.out.println("Не число: \"" + p + "\"");
            } catch (ArithmeticException e) {
                System.out.println("Ошибка диапазона byte: " + e.getMessage());
            }
        }

        try {
            int sum = 0;
            for (int i = 0; i < valid; i++) {
                sum += arr[i];
                if (sum < Byte.MIN_VALUE || sum > Byte.MAX_VALUE) {
                    throw new ArithmeticException("Сумма " + sum + " вне диапазона byte");
                }
            }
            System.out.println("Сумма (byte) = " + (byte) sum);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка вычисления: " + e.getMessage());
        }
    }
}
