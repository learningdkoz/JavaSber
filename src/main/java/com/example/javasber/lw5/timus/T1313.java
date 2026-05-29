package com.example.javasber.lw5.timus;

import java.io.*;
import java.util.*;

// Timus 1313. Some Words about Sport School.
// Дана матрица NxN, вывести её элементы по диагоналям (зигзаг от a[0][0]),
// каждая диагональ — слева-снизу вверх-направо.
public class T1313 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[][] a = new int[n][n];
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) a[i][j] = Integer.parseInt(st.nextToken());
        }
        StringBuilder sb = new StringBuilder();
        for (int s = 0; s < 2 * n - 1; s++) {
            int i = Math.min(s, n - 1);
            int j = s - i;
            while (i >= 0 && j < n) {
                sb.append(a[i][j]).append(' ');
                i--; j++;
            }
        }
        System.out.println(sb.toString().trim());
    }
}
