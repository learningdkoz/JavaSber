package com.example.javasber.lw3.examples;

// Пример 3. Вывод параметра до и после рекурсивного вызова
public class Example3 {

    static void printBeforeAfter(int x) {
        if (x >= 20) return;
        System.out.println("Перед вызовом: " + x);
        printBeforeAfter(2 * x + 1);
        System.out.println("После возврата: " + x);
    }

    public static void main(String[] args) {
        printBeforeAfter(1);
    }
}
