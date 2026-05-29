package com.example.javasber.lw5.tasks;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// Задание 6. Список int + делитель → числа, делящиеся без остатка.
// stdin: одно число — делитель, по умолчанию 3.
public class Task6 {
    static List<Integer> divisibleBy(List<Integer> in, int d) {
        return in.stream().filter(x -> x % d == 0).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int d = 3;
        if (s.hasNextInt()) d = s.nextInt();
        if (d == 0) { System.out.println("Делитель не может быть 0, выбираю 3."); d = 3; }

        List<Integer> src = List.of(1, 2, 3, 4, 6, 9, 10, 12, 15, 21);
        System.out.println("Делитель: " + d);
        System.out.println("Исходный: " + src);
        System.out.println("Кратные:  " + divisibleBy(src, d));
    }
}
