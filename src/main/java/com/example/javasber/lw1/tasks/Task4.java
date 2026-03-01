package com.example.javasber.lw1.tasks;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Название месяца: ");
        String month = in.nextLine();

        System.out.print("Количество дней: ");
        int days = in.nextInt();

        System.out.println(month + " содержит " + days + " дней.");
        in.close();
    }
}
