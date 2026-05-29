package com.example.javasber.lw2.timus;

import java.util.*;
import java.io.*;

// Timus 1001. Reverse Root
// Дана последовательность неотрицательных целых чисел (до 0 включительно).
// Вывести их квадратные корни в обратном порядке.
public class T1001 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        List<Double> roots = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            for (String token : line.trim().split("\\s+")) {
                if (token.isEmpty()) continue;
                int n = Integer.parseInt(token);
                if (n == 0) break;
                roots.add(Math.sqrt(n));
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = roots.size() - 1; i >= 0; i--) {
            sb.append(String.format("%.4f", roots.get(i))).append('\n');
        }
        System.out.print(sb);
    }
}
