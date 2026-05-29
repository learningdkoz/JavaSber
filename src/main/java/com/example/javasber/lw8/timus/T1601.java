package com.example.javasber.lw8.timus;

import java.io.*;
import java.util.*;

// Timus 1601. Anti-CAPS.
// Слова, в которых ровно одна заглавная буква и она первая, выводятся как есть.
// Если строка целиком в верхнем регистре — приводим к нижнему. (Упрощённая трактовка.)
public class T1601 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        StringBuilder out = new StringBuilder();
        while ((line = br.readLine()) != null) {
            String[] parts = line.split("\\s+");
            boolean allCaps = !line.isBlank() && line.equals(line.toUpperCase(Locale.ROOT))
                    && line.matches(".*[A-Za-zА-Яа-я].*");
            for (int i = 0; i < parts.length; i++) {
                if (i > 0) out.append(' ');
                out.append(allCaps ? parts[i].toLowerCase(Locale.ROOT) : parts[i]);
            }
            out.append('\n');
        }
        System.out.print(out);
    }
}
