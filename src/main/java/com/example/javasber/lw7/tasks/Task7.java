package com.example.javasber.lw7.tasks;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;
import java.nio.charset.StandardCharsets;

// Задание 7. Записать текст в файл и сообщить количество записанных символов.
// stdin: первая строка — имя файла, далее — текст (до EOF). Если ввода нет — демо-данные.
public class Task7 {
    public static void main(String[] args) throws IOException {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String name = stdin.ready() ? stdin.readLine() : null;

        StringBuilder body = new StringBuilder();
        if (name != null && !name.isBlank()) {
            String line;
            boolean first = true;
            while ((line = stdin.readLine()) != null) {
                if (!first) body.append('\n');
                body.append(line);
                first = false;
            }
        }

        File f;
        if (name == null || name.isBlank()) {
            f = WorkDir.file("write_demo.txt");
            body.setLength(0);
            body.append("Демо-текст для записи.\nВторая строка.\nТретья строка.");
        } else {
            f = new File(name.trim());
        }

        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8))) {
            bw.write(body.toString());
        }
        System.out.println("Записано в " + f.getName() + ": " + body.length() + " символов.");
        System.out.println("Содержимое:");
        try (BufferedReader br = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println("  " + line);
        }
        if (name == null) f.delete();
    }
}
