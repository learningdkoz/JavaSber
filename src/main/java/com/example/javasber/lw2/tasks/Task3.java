package com.example.javasber.lw2.tasks;

import java.util.Scanner;

public class Task3 {

    static String caesar(String text, int key) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c >= 'A' && c <= 'Z') {
                chars[i] = (char) ('A' + (c - 'A' + key + 26) % 26);
            } else if (c >= 'a' && c <= 'z') {
                chars[i] = (char) ('a' + (c - 'a' + key + 26) % 26);
            } else if (c >= 'А' && c <= 'Я') {
                chars[i] = (char) ('А' + (c - 'А' + key + 32) % 32);
            } else if (c >= 'а' && c <= 'я') {
                chars[i] = (char) ('а' + (c - 'а' + key + 32) % 32);
            }
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите текст для шифрования: ");
        String text = in.nextLine();

        System.out.print("Введите ключ: ");
        int key = Integer.parseInt(in.nextLine().trim());

        String encrypted = caesar(text, key);
        System.out.println("Текст после преобразования: " + encrypted);

        while (true) {
            System.out.print("Выполнить обратное преобразование? (y/n): ");
            String answer = in.nextLine().trim();
            if (answer.equals("y")) {
                System.out.println("Текст после преобразования: " + caesar(encrypted, -key));
                break;
            } else if (answer.equals("n")) {
                System.out.println("До свидания!");
                break;
            } else {
                System.out.println("Введите корректный ответ");
            }
        }

        in.close();
    }
}
