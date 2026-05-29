package com.example.javasber.lw7.tasks;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// Задание 4. Скопировать содержимое одного файла в другой.
public class Task4 {
    public static void main(String[] args) throws IOException {
        File src = WorkDir.file("src.txt");
        File dst = WorkDir.file("dst.txt");

        try (PrintWriter pw = new PrintWriter(src, "UTF-8")) {
            pw.println("копируем"); pw.println("этот"); pw.println("файл");
        }
        try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(src));
             BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(dst))) {
            byte[] buf = new byte[8192];
            int n, total = 0;
            while ((n = in.read(buf)) > 0) { out.write(buf, 0, n); total += n; }
            System.out.println("Скопировано " + total + " байт: " + src.getName() + " → " + dst.getName());
        }
        System.out.println("Содержимое " + dst.getName() + ":");
        try (BufferedReader br = new BufferedReader(new FileReader(dst, java.nio.charset.StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println("  " + line);
        }
        src.delete(); dst.delete();
    }
}
