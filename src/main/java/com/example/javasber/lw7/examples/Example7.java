package com.example.javasber.lw7.examples;

import com.example.javasber.lw7.util.WorkDir;
import java.io.*;

// 1.7 Сериализация: класс Person → файл → восстановление объекта.
public class Example7 {
    static class Person implements Serializable {
        private static final long serialVersionUID = 1L;
        String name; int age; String city;
        Person(String n, int a, String c) { name = n; age = a; city = c; }
        public String toString() { return "Person{name='" + name + "', age=" + age + ", city='" + city + "'}"; }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        File f = WorkDir.file("person.ser");
        Person src = new Person("Иван", 27, "Москва");

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {
            oos.writeObject(src);
            System.out.println("Сериализовано: " + src);
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Person dst = (Person) ois.readObject();
            System.out.println("Десериализовано: " + dst);
        }
        f.delete();
        System.out.println("Файл удалён.");
    }
}
