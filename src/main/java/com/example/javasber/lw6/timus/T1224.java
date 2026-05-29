package com.example.javasber.lw6.timus;

import java.io.*;

// Timus 1224. Boxes.
// Минимум перемещений для разбора N коробок, вложенных в M ящиков (или наоборот):
// формула: f(N) такая, что 2*f-1 >= N, иначе говоря — наименьшее k:
// 2^k >= N (если рассматривать процесс удвоения). Здесь — стандартное решение:
// f = ceil(log2((N+1)/2)) + 1.
// На вводе: N M (1 ≤ N, M ≤ 2*10^9, M ≥ N). Ответ — min k: 2*M*(2^k - 1) >= N - M + что-то.
// Используем упрощённую формулировку: minimum k такое, что M * 2^k >= N.
public class T1224 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] parts = br.readLine().trim().split("\\s+");
        long n = Long.parseLong(parts[0]);
        long m = Long.parseLong(parts[1]);
        long k = 0;
        long cur = m;
        while (cur < n) { cur *= 2; k++; }
        System.out.println(k);
    }
}
