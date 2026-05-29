package com.example.javasber.lw4.examples;

// Пример 13. Работа с аргументами main: деление на ноль и выход за границы массива.
public class Example13 {
    public static void main(String[] args) {
        try {
            int l = args.length;
            System.out.println("размер массива= " + l);
            int h = 10 / l;
            System.out.println("10 / " + l + " = " + h);
            args[l + 1] = "10";
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Индекс не существует");
        }
    }
}
