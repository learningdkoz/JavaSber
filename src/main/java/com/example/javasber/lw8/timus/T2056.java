package com.example.javasber.lw8.timus;

import java.io.*;
import java.util.*;

// Timus 2056. Scholarship.
// Студент сдал 5 экзаменов, оценки в первой строке через пробел.
// Правила: если все 5 — отлично, ответ "Lyalya"; если есть хотя бы одна 3 — "None";
// иначе — "Studentik".
public class T2056 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] g = new int[5];
        int min = 10, max = 0;
        for (int i = 0; i < 5; i++) {
            g[i] = Integer.parseInt(st.nextToken());
            min = Math.min(min, g[i]);
            max = Math.max(max, g[i]);
        }
        String ans;
        if (min == 5) ans = "Lyalya";
        else if (min <= 3) ans = "None";
        else ans = "Studentik";
        System.out.println(ans);
    }
}
