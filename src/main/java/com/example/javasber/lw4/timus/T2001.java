package com.example.javasber.lw4.timus;

import java.io.*;

// Timus 2001. Three Floors.
// На вводе три пары чисел (по 2 на строке): счёт по этажам. Вывести их в обратном порядке.
public class T2001 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] lines = new String[3];
        for (int i = 0; i < 3; i++) lines[i] = br.readLine();
        for (int i = 2; i >= 0; i--) System.out.println(lines[i]);
    }
}
