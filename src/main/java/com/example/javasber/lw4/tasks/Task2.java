package com.example.javasber.lw4.tasks;

import java.util.Scanner;

// Задание 2. Вывести столбец матрицы по индексу.
// Ошибки: ввод строки вместо числа; нет столбца с таким номером.
// На вводе: первая строка — индекс столбца (0-based). Матрица фиксирована для воспроизводимости.
public class Task2 {
    public static void main(String[] args) {
        int[][] m = {
                { 1,  2,  3,  4},
                { 5,  6,  7,  8},
                { 9, 10, 11, 12},
        };
        System.out.println("Матрица:");
        for (int[] row : m) {
            for (int v : row) System.out.printf("%4d", v);
            System.out.println();
        }

        Scanner in = new Scanner(System.in);
        System.out.print("Введите индекс столбца (0.." + (m[0].length - 1) + "): ");
        try {
            String s = in.hasNextLine() ? in.nextLine().trim() : "";
            int col = Integer.parseInt(s);
            System.out.println("Столбец " + col + ":");
            for (int[] row : m) System.out.println(row[col]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не число — " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: нет столбца с таким номером");
        } finally {
            System.out.println("Готово.");
        }
    }
}
