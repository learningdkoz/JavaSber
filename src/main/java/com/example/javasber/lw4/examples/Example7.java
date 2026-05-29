package com.example.javasber.lw4.examples;

// Пример 7. Нельзя перехватить брошенное исключение собственным catch,
// даже если перехватчик подходит — выброс происходит уже внутри catch.
public class Example7 {
    public static void main(String[] args) {
        try {
            try {
                System.out.println("0");
                throw new NullPointerException("ошибка");
            } catch (NullPointerException e) {
                System.out.println("1");
                throw new ArithmeticException("повторный выброс");
            } catch (ArithmeticException e) {
                System.out.println("2");
            }
            System.out.println("3");
        } catch (ArithmeticException outer) {
            System.out.println("Перехвачено снаружи: " + outer);
        }
    }
}
