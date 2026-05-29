package com.example.javasber.lw8.tasks;

import com.example.javasber.lw7.util.WorkDir;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.*;
import java.nio.charset.StandardCharsets;

// HTML 2.3. Сохранение распарсенных новостей в файл + обработка ошибок.
public class HtmlSaveNews {
    public static void main(String[] args) {
        String html = """
                <html><body>
                  <div class="news">
                    <div class="item"><span class="title">Релиз JavaSber 1.0</span><span class="date">2026-05-10</span></div>
                    <div class="item"><span class="title">Открытый семинар</span><span class="date">2026-05-25</span></div>
                  </div>
                </body></html>
                """;
        File out = WorkDir.file("news.txt");
        int attempts = 0;
        while (attempts < 3) {
            try {
                Document doc = Jsoup.parse(html); // здесь могла бы быть Jsoup.connect(URL).get()
                Elements items = doc.select("div.item");
                try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(out), StandardCharsets.UTF_8))) {
                    for (Element it : items) {
                        String t = it.selectFirst("span.title").text();
                        String d = it.selectFirst("span.date").text();
                        bw.write("[" + d + "] " + t);
                        bw.newLine();
                    }
                }
                System.out.println("Сохранено в " + out + " (" + items.size() + " элементов)");
                System.out.println("Содержимое:");
                try (BufferedReader br = new BufferedReader(new FileReader(out, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) System.out.println("  " + line);
                }
                return;
            } catch (Exception e) {
                attempts++;
                System.out.println("Ошибка попытки " + attempts + ": " + e.getMessage());
                if (attempts >= 3) System.out.println("Сдаюсь.");
            }
        }
    }
}
