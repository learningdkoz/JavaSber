package com.example.javasber.lw2.examples;

import java.util.Random;

public class Example1 {
    public static void main(String[] args) {
        int n = 10;
        int[] arr = new int[n];
        Random rnd = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = rnd.nextInt(100);
        }

        System.out.print("Массив: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        int min = arr[0];
        int minIndex = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }
        }

        System.out.println("Минимальный элемент: " + min);
        System.out.println("Индекс: " + minIndex);
    }
}
