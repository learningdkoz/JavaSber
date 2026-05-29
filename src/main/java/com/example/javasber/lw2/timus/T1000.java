package com.example.javasber.lw2.timus;

import java.math.BigInteger;
import java.io.*;

// Timus 1000. A+B Problem
// Даны два целых числа. Вывести их сумму.
public class T1000 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] parts = br.readLine().trim().split("\\s+");
        BigInteger a = new BigInteger(parts[0]);
        BigInteger b = new BigInteger(parts[1]);
        System.out.println(a.add(b));
    }
}
