package com.example.javasber.lw5.tasks;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

// Задание 2. Два массива int → новый массив с элементами, присутствующими в обоих.
public class Task2 {
    static int[] intersection(int[] a, int[] b) {
        Set<Integer> sb = Arrays.stream(b).boxed().collect(Collectors.toSet());
        return Arrays.stream(a).filter(sb::contains).distinct().toArray();
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6};
        int[] b = {4, 5, 6, 7, 8, 9};
        System.out.println("A: " + Arrays.toString(a));
        System.out.println("B: " + Arrays.toString(b));
        System.out.println("A ∩ B: " + Arrays.toString(intersection(a, b)));
    }
}
