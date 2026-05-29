package com.example.javasber.lw4.examples;

// Пример 10. Использование return в try и finally —
// finally перебивает возврат try.
public class Example10 {
    public static int m() {
        try {
            System.out.println("0");
            return 15;
        } finally {
            System.out.println("1");
            return 20;
        }
    }

    public static void main(String[] args) {
        System.out.println(m());
    }
}
