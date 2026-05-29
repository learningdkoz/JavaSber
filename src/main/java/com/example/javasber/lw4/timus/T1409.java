package com.example.javasber.lw4.timus;

import java.io.*;

// Timus 1409. Two Gangsters.
// Капитан A и капитан B по очереди называют числа 1..N; первым ходит A.
// На входе: N M — общее число солдат, и номер хода, на котором останется 1 солдат.
// Минимум и максимум — сколько солдат назовут A и B каждый соответственно.
// Простое решение: A = N - M, B = M - 1.
public class T1409 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] parts = br.readLine().trim().split("\\s+");
        long n = Long.parseLong(parts[0]);
        long m = Long.parseLong(parts[1]);
        System.out.println((n - m) + " " + (m - 1));
    }
}
