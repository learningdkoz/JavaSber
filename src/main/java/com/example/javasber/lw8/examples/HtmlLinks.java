package com.example.javasber.lw8.examples;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

// 1.4.2 Парсинг страницы и вывод ссылок.
// Для воспроизводимости (и отсутствия сетевых зависимостей) парсим встроенный HTML.
// Чтобы использовать сетевой URL, замените parse(...) на Jsoup.connect(URL).get().
public class HtmlLinks {
    public static void main(String[] args) {
        String html = """
                <html><body>
                  <h1>Демо</h1>
                  <ul>
                    <li><a href="https://itlearn.ru/first-steps">Первые шаги</a></li>
                    <li><a href="https://jsoup.org/">Jsoup</a></li>
                    <li><a href="/docs">Документация</a></li>
                  </ul>
                </body></html>
                """;
        Document doc = Jsoup.parse(html, "https://itlearn.ru/");
        Elements links = doc.select("a[href]");
        System.out.println("Найдено ссылок: " + links.size());
        for (Element a : links) {
            System.out.println("  " + a.text() + " → " + a.attr("abs:href"));
        }
    }
}
