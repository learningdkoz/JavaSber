package com.example.javasber.lw7.util;

import java.io.File;

// Общий каталог для файловых операций демо-задач.
// В Docker монтируется как /tmp/javasber; локально — текущая рабочая директория.
public final class WorkDir {
    private WorkDir() {}

    public static File root() {
        String env = System.getProperty("javasber.workdir", System.getenv("JAVASBER_WORKDIR"));
        File dir = (env != null && !env.isBlank()) ? new File(env) : new File("./.workdir");
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }

    public static File file(String name) {
        return new File(root(), name);
    }
}
