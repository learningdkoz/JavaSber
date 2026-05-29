package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// 1.2 Байтовый ввод/вывод: FileOutputStream и FileInputStream.
public class Example2 {
    public static void main(String[] args) throws IOException {
        File f = WorkDir.file("example_file.txt");
        String data = "Привет, JavaSber! Это байтовый ввод/вывод.";

        try (FileOutputStream out = new FileOutputStream(f)) {
            out.write(data.getBytes("UTF-8"));
            System.out.println("Записано " + data.getBytes("UTF-8").length + " байт.");
        }
        try (FileInputStream in = new FileInputStream(f)) {
            byte[] buf = in.readAllBytes();
            System.out.println("Прочитано: " + new String(buf, "UTF-8"));
        }
        f.delete();
        System.out.println("Файл удалён.");
    }
}
