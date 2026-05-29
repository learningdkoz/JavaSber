package com.example.javasber.lw3.timus;

import java.io.*;

// Timus 1068. Sum of Digits
// Дано натуральное число N. Найти сумму его цифр (рекурсивно).
// Input: N
// Output: сумма цифр
public class T1068 {

    static int digitSum(long n) {
        if (n < 10) return (int) n;
        return (int)(n % 10) + digitSum(n / 10);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine().trim());
        System.out.println(digitSum(n));
    }
}
