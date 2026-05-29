package com.example.javasber.lw4.examples;

// Пример 6. Последовательность перехвата должна соответствовать иерархии.
// Предок не должен перехватывать исключения раньше потомков.
// Исходный фрагмент из методички НЕ КОМПИЛИРУЕТСЯ.
// Ниже — закомментированный исходник + рабочая версия с корректным порядком.
public class Example6 {
    public static void main(String[] args) {
        /*
        // НЕ КОМПИЛИРУЕТСЯ: catch (Exception ...) идёт раньше потомка RuntimeException.
        try {
            System.out.println("0");
            throw new NullPointerException("ошибка");
        } catch (ArithmeticException e) {
            System.out.println("1");
        } catch (Exception e) {
            System.out.println("2");
        } catch (RuntimeException e) {
            System.out.println("3");
        }
        System.out.println("4");
        */
        System.out.println("Исходный пример 6 не компилируется (Exception перед RuntimeException).");
        System.out.println("Корректный порядок: сначала потомки, затем предки.\n");

        try {
            System.out.println("0");
            throw new NullPointerException("ошибка");
        } catch (ArithmeticException e) {
            System.out.println("1");
        } catch (RuntimeException e) {
            System.out.println("3");
        } catch (Exception e) {
            System.out.println("2");
        }
        System.out.println("4");
    }
}
