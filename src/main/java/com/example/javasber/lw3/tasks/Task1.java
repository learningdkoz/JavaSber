package com.example.javasber.lw3.tasks;

// Задание 1. Демонстрация примеров 1-5 + дерево рекурсивных вызовов Фибоначчи
public class Task1 {

    // Пример 1: прямая последовательность
    static void ex1(int x) {
        if (x >= 20) return;
        System.out.println(x);
        ex1(2 * x + 1);
    }

    // Пример 2: обратная последовательность
    static void ex2(int x) {
        if (x >= 20) return;
        ex2(2 * x + 1);
        System.out.println(x);
    }

    // Пример 3: до и после рекурсивного вызова
    static void ex3(int x) {
        if (x >= 20) return;
        System.out.println("  Перед: " + x);
        ex3(2 * x + 1);
        System.out.println("  После: " + x);
    }

    // Пример 4: факториал
    static long factorial(int n) {
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    // Пример 5: число Фибоначчи
    static long fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    // Пример 5 дополнение: дерево рекурсивных вызовов Фибоначчи с отступами
    static long fibTree(int n, int depth) {
        String indent = "  ".repeat(depth);
        System.out.print(indent + "fib(" + n + ")");
        if (n <= 1) {
            System.out.println(" = " + n);
            return n;
        }
        System.out.println();
        long result = fibTree(n - 1, depth + 1) + fibTree(n - 2, depth + 1);
        System.out.println(indent + "= " + result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== Пример 1: прямая последовательность (x=2*x+1) ===");
        ex1(1);

        System.out.println("\n=== Пример 2: обратная последовательность ===");
        ex2(1);

        System.out.println("\n=== Пример 3: до/после рекурсивного вызова ===");
        ex3(1);

        System.out.println("\n=== Пример 4: факториал ===");
        for (int i = 0; i <= 10; i++) {
            System.out.println(i + "! = " + factorial(i));
        }

        System.out.println("\n=== Пример 5: числа Фибоначчи (F(0)..F(10)) ===");
        for (int i = 0; i <= 10; i++) {
            System.out.print("F(" + i + ")=" + fib(i) + "  ");
        }
        System.out.println();

        System.out.println("\n=== Пример 5 (дополнение): дерево рекурсивных вызовов fib(5) ===");
        fibTree(5, 0);
    }
}
