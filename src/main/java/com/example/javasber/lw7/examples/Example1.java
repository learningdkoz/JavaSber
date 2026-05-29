package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.File;
import java.io.IOException;

// 1.1 Программа, работающая с классом File.
// Создаёт папку, файл, проверяет существование, выводит ход выполнения и удаляет.
public class Example1 {
    public static void main(String[] args) throws IOException {
        File folder = new File(WorkDir.root(), "example_folder");
        File file = new File(folder, "example_file.txt");

        if (!folder.exists()) {
            System.out.println("Создаю папку: " + folder);
            folder.mkdirs();
        } else {
            System.out.println("Папка уже существует: " + folder);
        }

        if (!file.exists()) {
            System.out.println("Создаю файл: " + file);
            file.createNewFile();
        } else {
            System.out.println("Файл уже существует: " + file);
        }

        System.out.println("Файл exists=" + file.exists() + ", size=" + file.length() + " bytes");

        if (file.exists()) { file.delete(); System.out.println("Файл удалён."); }
        if (folder.exists()) { folder.delete(); System.out.println("Папка удалена."); }
    }
}
