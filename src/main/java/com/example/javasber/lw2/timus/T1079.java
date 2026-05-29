package com.example.javasber.lw2.timus;

import java.io.*;

// Timus 1079. Maximum
// Дано N целых чисел. Найти максимальное.
public class T1079 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] parts = br.readLine().trim().split("\\s+");
        long max = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long x = Long.parseLong(parts[i]);
            if (x > max) max = x;
        }
        System.out.println(max);
    }
}
