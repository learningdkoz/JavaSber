package com.example.javasber.lw3.examples;

import java.util.Scanner;

// Пример 5. Вычисление числа Фибоначчи рекурсией
public class Example5 {

    static long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите номер в последовательности Фибоначчи: ");
        int n = in.nextInt();
        System.out.println("F(" + n + ") = " + fib(n));
        in.close();
    }
}
