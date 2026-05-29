package com.example.javasber.lw2.timus;

import java.io.*;
import java.util.*;

// Timus 1264. Binary Search
// Дан отсортированный массив из N чисел и Q запросов.
// Для каждого запроса вывести YES, если число присутствует в массиве, иначе NO.
public class T1264 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] parts = br.readLine().trim().split("\\s+");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = Integer.parseInt(parts[i]);
        Arrays.sort(arr);

        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < q; i++) {
            int x = Integer.parseInt(br.readLine().trim());
            sb.append(Arrays.binarySearch(arr, x) >= 0 ? "YES" : "NO").append('\n');
        }
        System.out.print(sb);
    }
}
