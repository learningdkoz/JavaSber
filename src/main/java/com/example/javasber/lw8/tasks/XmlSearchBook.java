package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.XmlCreate;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import java.io.*;
import java.util.*;
import java.util.stream.*;

// XML 2.2 (2). Поиск книг по автору или году с использованием Stream API.
// stdin (1 строка): автор ИЛИ год; по умолчанию — «Лев Толстой».
public class XmlSearchBook {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String query = stdin.ready() ? stdin.readLine() : null;
        if (query == null || query.isBlank()) query = "Лев Толстой";
        query = query.trim();

        File f = WorkDir.file("library.xml");
        if (!f.exists()) XmlCreate.main(new String[0]);

        DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = db.parse(f);
        NodeList list = doc.getElementsByTagName("book");

        List<Node> nodes = new ArrayList<>();
        for (int i = 0; i < list.getLength(); i++) nodes.add(list.item(i));

        String q = query;
        List<Element> found = nodes.stream()
                .filter(n -> n.getNodeType() == Node.ELEMENT_NODE)
                .map(n -> (Element) n)
                .filter(e -> text(e, "author").equalsIgnoreCase(q) || text(e, "year").equals(q))
                .collect(Collectors.toList());

        System.out.println("Запрос: " + query + ", найдено: " + found.size());
        for (Element e : found) {
            System.out.printf("• %s — %s (%s)%n", text(e, "title"), text(e, "author"), text(e, "year"));
        }
    }

    static String text(Element parent, String tag) {
        NodeList l = parent.getElementsByTagName(tag);
        return l.getLength() > 0 ? l.item(0).getTextContent() : "";
    }
}
