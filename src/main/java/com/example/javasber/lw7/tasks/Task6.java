package com.example.javasber.lw7.tasks;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;
import java.nio.charset.StandardCharsets;

// Задание 6. Поиск слова в файле. Вывести все строки, содержащие слово.
// stdin (две строки): имя файла, слово. По умолчанию — демонстрация на sample.txt и "java".
public class Task6 {
    public static void main(String[] args) throws IOException {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String fileName = stdin.ready() ? stdin.readLine() : null;
        String word = stdin.ready() ? stdin.readLine() : null;

        File f;
        boolean cleanup = false;
        if (fileName != null && !fileName.isBlank()) {
            f = new File(fileName.trim());
            if (!f.exists()) { System.out.println("Файл не найден: " + f); return; }
        } else {
            f = WorkDir.file("grep_demo.txt");
            try (PrintWriter pw = new PrintWriter(f, "UTF-8")) {
                pw.println("Java — это объектно-ориентированный язык.");
                pw.println("Python тоже популярен.");
                pw.println("Лучший компилируемый язык — Rust.");
                pw.println("Я люблю Java и Kotlin.");
            }
            cleanup = true;
        }
        if (word == null || word.isBlank()) word = "Java";

        System.out.println("Поиск слова \"" + word + "\" в " + f.getName() + ":");
        try (BufferedReader br = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
            String line; int ln = 0, hits = 0;
            while ((line = br.readLine()) != null) {
                ln++;
                if (line.contains(word)) { System.out.println("  [" + ln + "] " + line); hits++; }
            }
            System.out.println("Найдено вхождений: " + hits);
        }
        if (cleanup) f.delete();
    }
}
