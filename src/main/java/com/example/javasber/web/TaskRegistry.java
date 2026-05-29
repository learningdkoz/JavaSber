package com.example.javasber.web;

import jakarta.annotation.PostConstruct;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Service;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

@Service
public class TaskRegistry {

    private final Map<String, TaskMeta> byId = new LinkedHashMap<>();
    private final TaskHints hints;

    public TaskRegistry(TaskHints hints) {
        this.hints = hints;
    }

    @PostConstruct
    public void scan() throws Exception {
        var resolver = new PathMatchingResourcePatternResolver();
        List<TaskMeta> list = new ArrayList<>();
        String[] cats = {"examples", "tasks", "timus"};
        for (int lab = 1; lab <= 8; lab++) {
            for (String cat : cats) {
                String pattern = "classpath*:com/example/javasber/lw" + lab + "/" + cat + "/*.class";
                Resource[] resources;
                try {
                    resources = resolver.getResources(pattern);
                } catch (Exception e) { continue; }
                for (Resource r : resources) {
                    String fn = r.getFilename();
                    if (fn == null || fn.contains("$") || !fn.endsWith(".class")) continue;
                    String simple = fn.substring(0, fn.length() - 6);
                    String fqcn = "com.example.javasber.lw" + lab + "." + cat + "." + simple;
                    try {
                        Class<?> cls = Class.forName(fqcn);
                        Method m;
                        try { m = cls.getDeclaredMethod("main", String[].class); }
                        catch (NoSuchMethodException nsme) { continue; }
                        if (!Modifier.isPublic(m.getModifiers())) continue;
                        if (!Modifier.isStatic(m.getModifiers())) continue;
                        if (!m.getReturnType().equals(void.class)) continue;

                        String labKey = "lw" + lab;
                        String id = labKey + "." + cat + "." + simple;
                        String label = humanize(simple, cat);
                        String description = describeCategory(cat);
                        String hint = hints.hint(id);
                        list.add(new TaskMeta(id, labKey, cat, label, description, fqcn, hint));
                    } catch (Throwable t) { /* skip bad */ }
                }
            }
        }
        list.sort(Comparator
                .comparing(TaskMeta::lab)
                .thenComparing(TaskRegistry::categoryRank)
                .thenComparing(TaskRegistry::orderKey));
        list.forEach(t -> byId.put(t.id(), t));
    }

    public Collection<TaskMeta> all() {
        return byId.values();
    }

    public TaskMeta find(String id) {
        return byId.get(id);
    }

    private static int categoryRank(TaskMeta t) {
        return switch (t.category()) {
            case "examples" -> 0;
            case "tasks" -> 1;
            case "timus" -> 2;
            default -> 99;
        };
    }

    private static String orderKey(TaskMeta t) {
        StringBuilder digits = new StringBuilder();
        StringBuilder rest = new StringBuilder();
        String s = t.label();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) digits.append(c);
            else rest.append(c);
        }
        String n = digits.toString();
        String pad = "0000000000".substring(0, Math.max(0, 10 - n.length())) + n;
        return rest + "_" + pad;
    }

    private static String humanize(String simple, String cat) {
        if (cat.equals("timus") && simple.matches("T\\d+")) {
            return "Timus " + simple.substring(1);
        }
        if (simple.matches("Example\\d+")) {
            return "Пример " + simple.replace("Example", "");
        }
        if (simple.matches("Task\\d+")) {
            return "Задание " + simple.replace("Task", "");
        }
        if (simple.equals("CollectionBenchmark")) return "Бенчмарк коллекций";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < simple.length(); i++) {
            char c = simple.charAt(i);
            if (i > 0 && Character.isUpperCase(c) && Character.isLowerCase(simple.charAt(i - 1))) out.append(' ');
            out.append(i == 0 ? Character.toUpperCase(c) : c);
        }
        return out.toString();
    }

    private static String describeCategory(String cat) {
        return switch (cat) {
            case "examples" -> "Пример из методички";
            case "tasks" -> "Задание для самостоятельной работы";
            case "timus" -> "Задача с acm.timus.ru";
            default -> "";
        };
    }
}
