package com.example.javasber.lw3.tasks;

import java.util.Scanner;

// Задание 3. Рекурсивный ввод и вывод одномерного массива
public class Task3 {

    static void readArray(int[] arr, int i, Scanner in) {
        if (i >= arr.length) return;
        System.out.print("  arr[" + i + "] = ");
        arr[i] = in.nextInt();
        readArray(arr, i + 1, in);
    }

    static void printArray(int[] arr, int i) {
        if (i >= arr.length) return;
        System.out.print(arr[i] + " ");
        printArray(arr, i + 1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int n = in.nextInt();
        int[] arr = new int[n];

        System.out.println("Введите элементы:");
        readArray(arr, 0, in);

        System.out.print("Массив: ");
        printArray(arr, 0);
        System.out.println();
        in.close();
    }
}
