package com.example.javasber.web;

import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskRegistry registry;
    private final TaskRunner runner;

    public TaskController(TaskRegistry registry, TaskRunner runner) {
        this.registry = registry;
        this.runner = runner;
    }

    @GetMapping("/tasks")
    public Map<String, Object> list() {
        Map<String, List<Map<String, Object>>> labs = new LinkedHashMap<>();
        for (TaskMeta m : registry.all()) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", m.id());
            item.put("category", m.category());
            item.put("label", m.label());
            item.put("description", m.description());
            item.put("inputHint", m.inputHint());
            labs.computeIfAbsent(m.lab(), k -> new ArrayList<>()).add(item);
        }
        List<Map<String, Object>> labsList = labs.entrySet().stream()
                .map(e -> Map.<String, Object>of(
                        "lab", e.getKey(),
                        "title", labTitle(e.getKey()),
                        "subtitle", labSubtitle(e.getKey()),
                        "items", e.getValue()
                ))
                .collect(Collectors.toList());
        return Map.of("labs", labsList);
    }

    @PostMapping("/run")
    public Map<String, Object> run(@RequestBody RunRequest req) {
        TaskMeta m = registry.find(req.id());
        if (m == null) return Map.of("ok", false, "error", "Задача не найдена");
        TaskRunner.RunResult r = runner.run(m, req.stdin());
        return Map.of(
                "ok", r.ok(),
                "output", r.output(),
                "durationMs", r.durationMs(),
                "timedOut", r.timedOut(),
                "label", m.label(),
                "lab", m.lab()
        );
    }

    private static String labTitle(String lab) {
        return switch (lab) {
            case "lw1" -> "ЛР № 1";
            case "lw2" -> "ЛР № 2";
            case "lw3" -> "ЛР № 3";
            case "lw4" -> "ЛР № 4";
            case "lw5" -> "ЛР № 5";
            case "lw6" -> "ЛР № 6";
            case "lw7" -> "ЛР № 7";
            case "lw8" -> "ЛР № 8";
            default -> lab;
        };
    }

    private static String labSubtitle(String lab) {
        return switch (lab) {
            case "lw1" -> "Введение в Java";
            case "lw2" -> "Массивы и условные конструкции";
            case "lw3" -> "Коллекции и рекурсия";
            case "lw4" -> "Наследование. Исключения";
            case "lw5" -> "Функциональный стиль. Stream API";
            case "lw6" -> "Многопоточность";
            case "lw7" -> "Файловый ввод/вывод";
            case "lw8" -> "XML · JSON · HTML · Excel";
            default -> "";
        };
    }

    public record RunRequest(String id, String stdin) {}
}
