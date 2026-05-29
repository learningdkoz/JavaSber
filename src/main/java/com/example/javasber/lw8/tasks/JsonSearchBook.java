package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.JsonCreate;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

// JSON 2.2 (2). Поиск книг по автору.
// stdin (1 строка): автор; по умолчанию — «John Doe».
public class JsonSearchBook {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String author = stdin.ready() ? stdin.readLine() : null;
        if (author == null || author.isBlank()) author = "John Doe";
        author = author.trim();

        File f = WorkDir.file("library.json");
        if (!f.exists()) JsonCreate.main(new String[0]);

        JSONObject root;
        try (Reader r = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
            root = (JSONObject) new JSONParser().parse(r);
        }
        JSONArray arr = (JSONArray) root.get("books");
        List<Object> raw = arr;
        String a = author;
        long count = raw.stream()
                .filter(b -> b instanceof JSONObject)
                .map(b -> (JSONObject) b)
                .filter(b -> a.equalsIgnoreCase(String.valueOf(b.get("author"))))
                .peek(b -> System.out.println("• " + b.get("title") + " (" + b.get("year") + ")"))
                .count();
        System.out.println("Найдено: " + count + " по автору \"" + author + "\".");
    }
}
