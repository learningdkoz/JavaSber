package com.example.javasber.lw7.tasks;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// Задание 3. Подсчитать число строк в файле.
// stdin (опц.): имя файла; иначе создаётся демонстрационный sample.txt.
public class Task3 {
    public static void main(String[] args) throws IOException {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String name = stdin.ready() ? stdin.readLine() : null;
        File f;
        if (name != null && !name.isBlank()) {
            f = new File(name.trim());
            if (!f.exists()) { System.out.println("Файл не найден: " + f); return; }
        } else {
            f = WorkDir.file("sample.txt");
            try (PrintWriter pw = new PrintWriter(f, "UTF-8")) {
                pw.println("первая"); pw.println("вторая"); pw.println("третья"); pw.println("четвёртая");
            }
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f, java.nio.charset.StandardCharsets.UTF_8))) {
            int n = 0;
            while (br.readLine() != null) n++;
            System.out.println("Строк в " + f + ": " + n);
        }
    }
}
