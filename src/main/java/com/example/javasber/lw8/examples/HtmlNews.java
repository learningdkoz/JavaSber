package com.example.javasber.lw8.examples;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

// 1.4.3 Парсинг новостей: тема + дата.
// Аналогично HtmlLinks — встроенный HTML вместо сетевого запроса.
public class HtmlNews {
    public static void main(String[] args) {
        String html = """
                <html><body>
                  <div class="news">
                    <div class="item"><span class="title">Новый набор</span><span class="date">2026-03-01</span></div>
                    <div class="item"><span class="title">Конференция UrFU</span><span class="date">2026-04-12</span></div>
                    <div class="item"><span class="title">Хакатон Java</span><span class="date">2026-05-20</span></div>
                  </div>
                </body></html>
                """;
        Document doc = Jsoup.parse(html);
        Elements items = doc.select("div.item");
        System.out.println("Новостей: " + items.size());
        for (Element it : items) {
            String title = it.selectFirst("span.title").text();
            String date  = it.selectFirst("span.date").text();
            System.out.printf("  [%s] %s%n", date, title);
        }
    }
}
