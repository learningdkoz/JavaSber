package com.example.javasber.lw1.tasks;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Имя: ");
        String name = in.nextLine();

        System.out.print("Возраст: ");
        int age = in.nextInt();

        System.out.println("Пользователь: " + name + ", возраст: " + age);
        in.close();
    }
}
