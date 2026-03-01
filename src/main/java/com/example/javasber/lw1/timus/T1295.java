package com.example.javasber.lw1.timus;

import java.io.*;

public class T1295 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine().trim());

        int zeros;
        if (n % 4 == 0) {
            zeros = 0;
        } else if (n % 2 == 0) {
            zeros = 1;
        } else {
            if (n % 4 == 1 && n % 5 != 0) zeros = 1;
            else zeros = 2;
        }

        System.out.print(zeros);
    }
}
