package com.example.javasber.lw3.examples;

// Пример 2. Вывод той же последовательности в обратном порядке
public class Example2 {

    static void runReversed(int x) {
        if (x >= 20) return;
        runReversed(2 * x + 1);
        System.out.println(x);
    }

    public static void main(String[] args) {
        runReversed(1);
    }
}
