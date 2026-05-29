package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.JsonCreate;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;

// JSON 2.2 (3). Удаление книги по названию.
// stdin (1 строка): название; по умолчанию — «Ruby Programming».
public class JsonDeleteBook {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String title = stdin.ready() ? stdin.readLine() : null;
        if (title == null || title.isBlank()) title = "Ruby Programming";
        title = title.trim();

        File f = WorkDir.file("library.json");
        if (!f.exists()) JsonCreate.main(new String[0]);

        JSONObject root;
        try (Reader r = new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8)) {
            root = (JSONObject) new JSONParser().parse(r);
        }
        JSONArray arr = (JSONArray) root.get("books");
        int before = arr.size();
        Iterator<?> it = arr.iterator();
        while (it.hasNext()) {
            JSONObject b = (JSONObject) it.next();
            if (title.equalsIgnoreCase(String.valueOf(b.get("title")))) it.remove();
        }
        try (Writer w = new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8)) {
            w.write(root.toJSONString());
        }
        System.out.println("Удалено: " + (before - arr.size()));
        System.out.println("Осталось книг: " + arr.size());
    }
}
