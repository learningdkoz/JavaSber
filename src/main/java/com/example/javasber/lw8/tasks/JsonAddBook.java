package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.JsonCreate;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;
import java.nio.charset.StandardCharsets;

// JSON 2.2 (1). Добавление новой книги.
// stdin: три строки — title, author, year. По умолчанию — Kotlin / J. Smith / 2020.
public class JsonAddBook {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String title  = read(stdin, "Kotlin Programming");
        String author = read(stdin, "Jane Smith");
        String year   = read(stdin, "2020");

        File f = WorkDir.file("library.json");
        if (!f.exists()) JsonCreate.main(new String[0]);

        JSONObject root;
        try (Reader r = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
            root = (JSONObject) new JSONParser().parse(r);
        }
        JSONArray arr = (JSONArray) root.get("books");
        JSONObject nb = new JSONObject();
        nb.put("title", title); nb.put("author", author); nb.put("year", year);
        arr.add(nb);

        try (Writer w = new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8)) {
            w.write(root.toJSONString());
        }
        System.out.println("Добавлено: " + nb.toJSONString());
        System.out.println("Всего книг: " + arr.size());
    }

    static String read(BufferedReader r, String def) throws IOException {
        if (!r.ready()) return def;
        String s = r.readLine();
        return (s == null || s.isBlank()) ? def : s.trim();
    }
}
