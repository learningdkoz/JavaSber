package com.example.javasber.lw2.tasks;

import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        int n = 10;
        int[] arr = new int[n];
        Random rnd = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = rnd.nextInt(10);
        }

        System.out.print("Массив: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        int min = arr[0];
        for (int x : arr) if (x < min) min = x;

        System.out.println("Минимальный элемент: " + min);
        System.out.print("Индексы минимального элемента: ");
        for (int i = 0; i < n; i++) {
            if (arr[i] == min) System.out.print(i + " ");
        }
        System.out.println();
    }
}
