package com.example.javasber.lw1.tasks;

import java.time.Year;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Возраст: ");
        int age = in.nextInt();

        int currentYear = Year.now().getValue();
        int birthYear = currentYear - age;

        System.out.println("Год рождения: " + birthYear);
        in.close();
    }
}
