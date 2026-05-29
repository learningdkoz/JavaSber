package com.example.javasber.web;

import org.commonmark.ext.gfm.tables.TablesExtension;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ReportController {

    private static final List<?> EXTENSIONS = List.of(TablesExtension.create());
    private static final Parser PARSER = Parser.builder().extensions((List) EXTENSIONS).build();
    private static final HtmlRenderer RENDERER = HtmlRenderer.builder().extensions((List) EXTENSIONS).build();

    @GetMapping(value = "/report/{lab}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> report(@PathVariable String lab) {
        if (!lab.matches("lw[1-8]")) {
            return Map.of("ok", false, "error", "Неверный идентификатор лабораторной");
        }
        String path = "com/example/javasber/" + lab + "/report.md";
        try (InputStream in = new ClassPathResource(path).getInputStream()) {
            String md = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            Node doc = PARSER.parse(md);
            String html = RENDERER.render(doc);
            return Map.of("ok", true, "lab", lab, "html", html, "markdown", md);
        } catch (Exception e) {
            return Map.of("ok", false, "error", "Отчёт не найден: " + path);
        }
    }
}
