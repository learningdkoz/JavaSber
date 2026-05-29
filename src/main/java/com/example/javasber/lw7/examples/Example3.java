package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// 1.3 Символьный ввод/вывод: FileReader и FileWriter.
public class Example3 {
    public static void main(String[] args) throws IOException {
        File f = WorkDir.file("example_file.txt");
        String data = "Файлы через символьные потоки — это удобно.";

        try (FileWriter w = new FileWriter(f)) {
            w.write(data);
        }
        try (FileReader r = new FileReader(f)) {
            StringBuilder sb = new StringBuilder();
            int c;
            while ((c = r.read()) != -1) sb.append((char) c);
            System.out.println("Прочитано: " + sb);
        }
        f.delete();
        System.out.println("Файл удалён.");
    }
}
