package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.stream.Collectors;

// Задание 4. Список чисел → список их квадратов.
public class Task4 {
    static List<Integer> squares(List<Integer> in) {
        return in.stream().map(x -> x * x).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> src = List.of(1, 2, 3, 4, 5);
        System.out.println("Исходный: " + src);
        System.out.println("Квадраты: " + squares(src));
    }
}
