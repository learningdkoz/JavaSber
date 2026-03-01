package com.example.javasber.lw1.tasks;

import java.time.Year;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Имя: ");
        String name = in.nextLine();

        System.out.print("Год рождения: ");
        int birthYear = in.nextInt();

        int currentYear = Year.now().getValue();
        int age = currentYear - birthYear;

        System.out.println("Имя: " + name + ", возраст: " + age);
        in.close();
    }
}
