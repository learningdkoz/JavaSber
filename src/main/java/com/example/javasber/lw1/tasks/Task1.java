package com.example.javasber.lw1.tasks;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Фамилия: ");
        String lastName = in.nextLine();

        System.out.print("Имя: ");
        String firstName = in.nextLine();

        System.out.print("Отчество: ");
        String patronymic = in.nextLine();

        System.out.println("Hello " + lastName + " " + firstName + " " + patronymic);
        in.close();
    }
}
