package com.example.javasber.lw2.examples;

public class Example2 {

    static String shift(String text, int key) {
        char[] chars = text.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] = (char) (chars[i] + key);
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        String original = "Hello, World!";
        int key = 3;

        String encrypted = shift(original, key);
        System.out.println("Исходная строка:       " + original);
        System.out.println("После сдвига на " + key + ":    " + encrypted);
        System.out.println("Обратное преобразование: " + shift(encrypted, -key));
    }
}
