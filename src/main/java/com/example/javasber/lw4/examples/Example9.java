package com.example.javasber.lw4.examples;

// Пример 9. Возврат значения + finally. finally выполнится после return.
public class Example9 {
    public static int m() {
        try {
            System.out.println("0");
            return 55;
        } finally {
            System.out.println("1");
        }
    }

    public static void main(String[] args) {
        System.out.println(m());
    }
}
