package com.example.javasber.lw4.examples;

// Пример 2. Исключение перехвачено перехватчиком предка.
public class Example2 {
    public static void main(String[] args) {
        try {
            System.out.println("0");
            if (true) throw new RuntimeException("Непроверяемая ошибка");
            System.out.println("1"); // недостижимо без if(true)
        } catch (Exception e) {
            System.out.println("2 " + e);
        }
        System.out.println("3");
    }
}
