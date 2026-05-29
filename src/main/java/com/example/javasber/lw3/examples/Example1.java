package com.example.javasber.lw3.examples;

// Пример 1. Вывод последовательности x = 2*x+1, 0 ≤ x < 20 (прямой порядок)
public class Example1 {

    static void run(int x) {
        if (x >= 20) return;
        System.out.println(x);
        run(2 * x + 1);
    }

    public static void main(String[] args) {
        run(1);
    }
}
