package com.example.javasber.lw3.examples;

import java.util.Scanner;

// Пример 4. Вычисление факториала рекурсией
public class Example4 {

    static long factorial(int n) {
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = in.nextInt();
        System.out.println(n + "! = " + factorial(n));
        in.close();
    }
}
