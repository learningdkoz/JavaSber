package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;
import java.nio.charset.StandardCharsets;

// 1.6 PrintWriter — удобный класс для записи в файл и вывода на консоль.
public class Example6 {
    public static void main(String[] args) throws IOException {
        File f = WorkDir.file("printwriter.txt");

        try (PrintWriter pw = new PrintWriter(f, StandardCharsets.UTF_8)) {
            pw.print("без переноса; ");
            pw.println("с переносом.");
            pw.printf("число: %d, дробь: %.2f%n", 42, 3.14);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println("> " + line);
        }
        f.delete();
        System.out.println("Файл удалён.");
    }
}
