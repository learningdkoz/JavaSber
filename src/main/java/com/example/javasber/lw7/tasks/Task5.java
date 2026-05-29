package com.example.javasber.lw7.tasks;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// Задание 5. Запросить имя файла и вывести его размер в байтах.
// stdin (опц.): имя файла. Если ввода нет — генерируется файл произвольного размера.
public class Task5 {
    public static void main(String[] args) throws IOException {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String name = stdin.ready() ? stdin.readLine() : null;
        File f;
        if (name != null && !name.isBlank()) {
            f = new File(name.trim());
            if (!f.exists()) { System.out.println("Файл не найден: " + f); return; }
        } else {
            f = WorkDir.file("size_demo.bin");
            byte[] data = new byte[4242];
            for (int i = 0; i < data.length; i++) data[i] = (byte) i;
            try (FileOutputStream out = new FileOutputStream(f)) { out.write(data); }
        }
        System.out.println("Файл: " + f);
        System.out.println("Размер: " + f.length() + " байт");
        if (name == null) f.delete();
    }
}
