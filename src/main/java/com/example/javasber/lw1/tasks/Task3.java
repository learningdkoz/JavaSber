package com.example.javasber.lw1.tasks;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("День недели: ");
        String day = in.nextLine();

        System.out.print("Месяц: ");
        String month = in.nextLine();

        System.out.print("Дата (число): ");
        int date = in.nextInt();

        System.out.println("Сегодня: " + day + ", " + date + " " + month);
        in.close();
    }
}
