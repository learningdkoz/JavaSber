package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// 1.4 Буферизация: BufferedReader/BufferedWriter поверх FileReader/FileWriter.
public class Example4 {
    public static void main(String[] args) throws IOException {
        File f = WorkDir.file("example_file.txt");
        String[] lines = {"Строка 1", "Строка 2", "Строка 3"};

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            for (String s : lines) { bw.write(s); bw.newLine(); }
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println("> " + line);
        }
        f.delete();
        System.out.println("Файл удалён.");
    }
}
