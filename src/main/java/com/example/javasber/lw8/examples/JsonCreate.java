package com.example.javasber.lw8.examples;

import com.example.javasber.lw7.util.WorkDir;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import java.io.*;
import java.nio.charset.StandardCharsets;

// 1.3.2 Создание JSON-файла со списком книг.
public class JsonCreate {
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        JSONArray books = new JSONArray();
        books.add(book("Java Programming", "John Doe", "2015"));
        books.add(book("Python Programming", "Jane Smith", "2018"));
        books.add(book("Ruby Programming", "Bob Johnson", "2016"));

        JSONObject root = new JSONObject();
        root.put("books", books);

        File f = WorkDir.file("library.json");
        try (Writer w = new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8)) {
            w.write(root.toJSONString());
        }
        System.out.println("Создан: " + f);
        System.out.println(root.toJSONString());
    }

    @SuppressWarnings("unchecked")
    static JSONObject book(String title, String author, String year) {
        JSONObject b = new JSONObject();
        b.put("title", title); b.put("author", author); b.put("year", year);
        return b;
    }
}
