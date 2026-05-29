package com.example.javasber.lw4.examples;

// Пример 8. Генерация исключения в методе с finally.
public class Example8 {
    public static int m() {
        try {
            System.out.println("0");
            throw new RuntimeException();
        } finally {
            System.out.println("1");
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println(m());
        } catch (RuntimeException e) {
            System.out.println("main: пробросилось " + e);
        }
    }
}
