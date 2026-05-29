package com.example.javasber.lw5.tasks;

import java.util.Arrays;

// Задание 1. Массив int → новый массив, содержащий только чётные числа.
public class Task1 {
    static int[] evens(int[] src) {
        return Arrays.stream(src).filter(x -> x % 2 == 0).toArray();
    }

    public static void main(String[] args) {
        int[] src = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Исходный: " + Arrays.toString(src));
        System.out.println("Чётные:   " + Arrays.toString(evens(src)));
    }
}
