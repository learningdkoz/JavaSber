package com.example.javasber.lw8.examples;

import com.example.javasber.lw7.util.WorkDir;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;
import java.io.*;

// 1.2.1 Создание XML-файла (вариант 1 — список книг).
public class XmlCreate {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        Document doc = db.newDocument();

        Element library = doc.createElement("library");
        doc.appendChild(library);

        library.appendChild(book(doc, "Война и мир", "Лев Толстой", "1869"));
        library.appendChild(book(doc, "Мастер и Маргарита", "Михаил Булгаков", "1967"));

        File out = WorkDir.file("library.xml");
        Transformer t = TransformerFactory.newInstance().newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        t.transform(new DOMSource(doc), new StreamResult(out));

        System.out.println("Создан: " + out);
        try (BufferedReader br = new BufferedReader(new FileReader(out, java.nio.charset.StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
        }
    }

    static Element book(Document doc, String title, String author, String year) {
        Element b = doc.createElement("book");
        Element t = doc.createElement("title"); t.setTextContent(title); b.appendChild(t);
        Element a = doc.createElement("author"); a.setTextContent(author); b.appendChild(a);
        Element y = doc.createElement("year"); y.setTextContent(year); b.appendChild(y);
        return b;
    }
}
