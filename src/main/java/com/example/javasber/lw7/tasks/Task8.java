package com.example.javasber.lw7.tasks;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// Задание 8. Сохранение объекта в файл и его восстановление.
// Класс Book реализует Serializable.
public class Task8 {
    static class Book implements Serializable {
        private static final long serialVersionUID = 1L;
        String title, author;
        int year;
        double price;
        Book(String t, String a, int y, double p) { title = t; author = a; year = y; price = p; }
        public String toString() {
            return "Book{title='" + title + "', author='" + author + "', year=" + year + ", price=" + price + "}";
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        File f = WorkDir.file("book.ser");
        Book src = new Book("Чистый код", "Роберт Мартин", 2008, 1490.0);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
            oos.writeObject(src);
            System.out.println("Записано: " + src);
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Book dst = (Book) ois.readObject();
            System.out.println("Прочитано:");
            System.out.println("  title  = " + dst.title);
            System.out.println("  author = " + dst.author);
            System.out.println("  year   = " + dst.year);
            System.out.println("  price  = " + dst.price);
        }
        f.delete();
    }
}
