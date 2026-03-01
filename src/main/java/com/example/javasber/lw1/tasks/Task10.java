package com.example.javasber.lw1.tasks;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("x: ");
        int x = in.nextInt();

        System.out.print("y: ");
        int y = in.nextInt();

        System.out.println("Сумма: " + (x + y));
        System.out.println("Разность x - y: " + (x - y));
        in.close();
    }
}
