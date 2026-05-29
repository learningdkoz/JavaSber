package com.example.javasber.lw3.tasks;

import java.util.Scanner;

// Задание 2. Рекурсивный перевод целого числа в двоичную систему счисления
public class Task2 {

    static String toBinary(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";
        return toBinary(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = in.nextInt();
        System.out.println(n + " в двоичной системе: " + toBinary(n));
        in.close();
    }
}
