package com.example.javasber.lw2.tasks;

public class Task2 {

    public static void main(String[] args) {
        int rows = 4, cols = 4;
        int[][] matrix = new int[rows][cols];

        int top = 0, bottom = rows - 1, left = 0, right = cols - 1;
        int num = 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++)  matrix[top][i] = num++;
            top++;
            for (int i = top; i <= bottom; i++)  matrix[i][right] = num++;
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) matrix[bottom][i] = num++;
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) matrix[i][left] = num++;
                left++;
            }
        }

        System.out.println("Матрица " + rows + "x" + cols + ", заполненная змейкой:");
        for (int[] row : matrix) {
            for (int x : row) System.out.printf("%4d", x);
            System.out.println();
        }
    }
}
