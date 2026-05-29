package com.example.javasber.lw7.timus;

import java.io.*;
import java.util.*;

// Timus 1545. Hieroglyphs.
// Дано N слов и две буквы. Вывести слова, начинающиеся с этих букв.
// Простая обработка построчного ввода.
public class T1545 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        List<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) words.add(br.readLine().trim());
        String pair = br.readLine().trim();
        String[] ab = pair.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            if (!w.isEmpty() && (w.charAt(0) == ab[0].charAt(0) || w.charAt(0) == ab[1].charAt(0))) {
                sb.append(w).append('\n');
            }
        }
        System.out.print(sb);
    }
}
