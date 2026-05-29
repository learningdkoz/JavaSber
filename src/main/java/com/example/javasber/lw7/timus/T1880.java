package com.example.javasber.lw7.timus;

import java.io.*;
import java.util.*;

// Timus 1880. Psych Up's Eigenvalues.
// Даны три множества чисел. Вывести количество элементов, входящих во все три.
// Формат: для каждого множества — строка с N, затем строка с N чисел.
public class T1880 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Set<Integer>[] sets = new HashSet[3];
        for (int s = 0; s < 3; s++) {
            int n = Integer.parseInt(br.readLine().trim());
            sets[s] = new HashSet<>(n * 2);
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) sets[s].add(Integer.parseInt(st.nextToken()));
        }
        int count = 0;
        for (int v : sets[0]) if (sets[1].contains(v) && sets[2].contains(v)) count++;
        System.out.println(count);
    }
}
