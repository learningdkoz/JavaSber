package com.example.javasber.web;

public record TaskMeta(
        String id,
        String lab,
        String category,
        String label,
        String description,
        String className,
        String inputHint
) {
}
