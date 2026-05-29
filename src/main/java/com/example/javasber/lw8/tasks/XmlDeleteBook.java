package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import com.example.javasber.lw8.examples.XmlCreate;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;
import java.io.*;

// XML 2.2 (3). Удаление книги по названию.
// stdin (1 строка): название книги; по умолчанию — «Война и мир».
public class XmlDeleteBook {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        String title = stdin.ready() ? stdin.readLine() : null;
        if (title == null || title.isBlank()) title = "Война и мир";
        title = title.trim();

        File f = WorkDir.file("library.xml");
        if (!f.exists()) XmlCreate.main(new String[0]);

        DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = db.parse(f);
        NodeList list = doc.getElementsByTagName("book");
        int removed = 0;
        for (int i = list.getLength() - 1; i >= 0; i--) {
            Element b = (Element) list.item(i);
            NodeList ts = b.getElementsByTagName("title");
            if (ts.getLength() > 0 && ts.item(0).getTextContent().equalsIgnoreCase(title)) {
                b.getParentNode().removeChild(b);
                removed++;
            }
        }

        Transformer tr = TransformerFactory.newInstance().newTransformer();
        tr.setOutputProperty(OutputKeys.INDENT, "yes");
        tr.transform(new DOMSource(doc), new StreamResult(f));

        System.out.println("Удалено элементов с title=\"" + title + "\": " + removed);
        System.out.println("Осталось книг: " + doc.getElementsByTagName("book").getLength());
    }
}
