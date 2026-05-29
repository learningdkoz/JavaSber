package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;
import java.nio.charset.StandardCharsets;

// 1.5 Преобразование байтовых потоков в символьные с указанием кодировки.
// input.txt → читаем (UTF-8) → записываем в output.txt в верхнем регистре.
public class Example5 {
    public static void main(String[] args) throws IOException {
        File in = WorkDir.file("input.txt");
        File out = WorkDir.file("output.txt");

        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(in), StandardCharsets.UTF_8))) {
            bw.write("hello world\nпривет мир\nstreams demo");
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(in), StandardCharsets.UTF_8));
             BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(out), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line.toUpperCase());
                bw.newLine();
            }
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(out), StandardCharsets.UTF_8))) {
            System.out.println("Содержимое output.txt:");
            String line;
            while ((line = br.readLine()) != null) System.out.println("  " + line);
        }
        in.delete(); out.delete();
        System.out.println("Файлы удалены.");
    }
}
