package com.example.javasber.lw5.timus;

import java.io.*;
import java.util.stream.Stream;

// Timus 1209. 1, 10, 100, 1000…
// Последовательность 1 1 0 1 0 0 1 0 0 0 1 …
// Для номера N: вернуть 1 если N — индекс «1», иначе 0.
// «1» стоят на позициях k*(k-1)/2 + 1 (треугольные числа +1) → N=1,2,4,7,11,16,…
// Условие: существует k такое, что k*(k-1)/2 + 1 == N → 8N-7 — квадрат целого.
// stdin: первая строка — число тестов K, затем K строк по одному N.
public class T1209 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            long n = Long.parseLong(br.readLine().trim());
            long d = 8L * n - 7L;
            long r = (long) Math.sqrt((double) d);
            int ans = 0;
            for (long t = Math.max(0, r - 2); t <= r + 2; t++) {
                if (t * t == d) { ans = 1; break; }
            }
            sb.append(ans).append(' ');
        }
        System.out.println(sb.toString().trim());
    }
}
