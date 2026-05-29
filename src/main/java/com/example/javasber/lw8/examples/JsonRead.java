package com.example.javasber.lw8.examples;

import com.example.javasber.lw7.util.WorkDir;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;
import java.nio.charset.StandardCharsets;

// 1.3.3 Чтение JSON-файла со списком книг.
public class JsonRead {
    public static void main(String[] args) throws Exception {
        File f = WorkDir.file("library.json");
        if (!f.exists()) {
            JsonCreate.main(new String[0]);
            System.out.println("---");
        }
        try (Reader r = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
            JSONObject root = (JSONObject) new JSONParser().parse(r);
            JSONArray arr = (JSONArray) root.get("books");
            System.out.println("Найдено книг: " + arr.size());
            for (Object o : arr) {
                JSONObject b = (JSONObject) o;
                System.out.printf("• %s — %s (%s)%n", b.get("title"), b.get("author"), b.get("year"));
            }
        }
    }
}
