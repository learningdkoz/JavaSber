package com.example.javasber.lw8.examples;

import com.example.javasber.lw7.util.WorkDir;
import javax.xml.parsers.*;
import org.w3c.dom.*;
import java.io.File;

// 1.2.2 Чтение XML-файла и вывод книг.
public class XmlRead {
    public static void main(String[] args) throws Exception {
        File f = WorkDir.file("library.xml");
        if (!f.exists()) {
            XmlCreate.main(new String[0]);
            System.out.println("---");
        }
        DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = db.parse(f);
        Element root = doc.getDocumentElement();
        System.out.println("Корневой элемент: " + root.getNodeName());

        NodeList books = doc.getElementsByTagName("book");
        for (int i = 0; i < books.getLength(); i++) {
            Element b = (Element) books.item(i);
            String title = text(b, "title");
            String author = text(b, "author");
            String year = text(b, "year");
            System.out.printf("• %s — %s (%s)%n", title, author, year);
        }
    }

    static String text(Element parent, String tag) {
        NodeList l = parent.getElementsByTagName(tag);
        return l.getLength() > 0 ? l.item(0).getTextContent() : "";
    }
}
