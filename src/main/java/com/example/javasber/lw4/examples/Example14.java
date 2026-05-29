package com.example.javasber.lw4.examples;

// Пример 14. Обработка исключения, порождённого в одном методе, в другом.
public class Example14 {
    public static void m(int x) throws ArithmeticException {
        int h = 10 / x;
        System.out.println("m: 10 / " + x + " = " + h);
    }

    public static void main(String[] args) {
        try {
            int l = args.length;
            System.out.println("размер массива= " + l);
            m(l);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: Деление на ноль");
        }
    }
}
