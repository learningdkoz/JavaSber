package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.XmlCreate;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;
import java.io.*;

// XML 2.2 (1). Добавление новой книги в XML.
// stdin: три строки — title, author, year. По умолчанию — «Сильмариллион» / Толкин / 1977.
public class XmlAddBook {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String title  = read(stdin, "Сильмариллион");
        String author = read(stdin, "Дж. Р. Р. Толкин");
        String year   = read(stdin, "1977");

        File f = WorkDir.file("library.xml");
        if (!f.exists()) XmlCreate.main(new String[0]);

        DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = db.parse(f);
        Element root = doc.getDocumentElement();

        Element book = doc.createElement("book");
        Element t = doc.createElement("title"); t.setTextContent(title); book.appendChild(t);
        Element a = doc.createElement("author"); a.setTextContent(author); book.appendChild(a);
        Element y = doc.createElement("year"); y.setTextContent(year); book.appendChild(y);
        root.appendChild(book);

        Transformer tr = TransformerFactory.newInstance().newTransformer();
        tr.setOutputProperty(OutputKeys.INDENT, "yes");
        tr.transform(new DOMSource(doc), new StreamResult(f));

        System.out.println("Добавлено: " + title + " / " + author + " / " + year);
        System.out.println("Всего книг: " + doc.getElementsByTagName("book").getLength());
    }

    static String read(BufferedReader r, String def) throws IOException {
        if (!r.ready()) return def;
        String s = r.readLine();
        return (s == null || s.isBlank()) ? def : s.trim();
    }
}
