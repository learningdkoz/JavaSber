package com.example.javasber.lw4.examples;

// Пример 5. Исключение не перехвачено — пробрасывается дальше.
public class Example5 {
    public static void main(String[] args) {
        try {
            try {
                System.out.println("0");
                throw new RuntimeException("ошибка");
            } catch (NullPointerException e) {
                System.out.println("1");
            }
            System.out.println("2");
        } catch (RuntimeException ex) {
            System.out.println("Пример 5: исключение " + ex + " не перехвачено внутренним catch и улетело наружу");
        }
    }
}
