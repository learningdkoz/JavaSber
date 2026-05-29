package com.example.javasber.lw3.timus;

import java.util.*;
import java.io.*;

// Timus 1025. Democracy in Danger
// Парламент из N членов. Чтобы принять закон, нужно большинство голосов.
// Каждый член имеет цену подкупа. Найти минимальную стоимость для подкупа большинства.
// Input: N (нечётное), затем N чисел — стоимость каждого члена
// Output: минимальная сумма подкупа
public class T1025 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] costs = Arrays.stream(br.readLine().trim().split("\\s+"))
                .mapToInt(Integer::parseInt).toArray();
        Arrays.sort(costs);
        int need = n / 2 + 1;
        long sum = 0;
        for (int i = 0; i < need; i++) sum += costs[i];
        System.out.println(sum);
    }
}
