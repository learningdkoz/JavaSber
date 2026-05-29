package com.example.javasber.lw6.tasks;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

// Задание 1. Два потока выводят имя и текущее время.
// В оригинале — 10 секунд; здесь сокращено до 3 секунд для отзывчивости веб-запуска.
public class Task1 {
    public static void main(String[] args) throws InterruptedException {
        Runnable job = () -> {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("HH:mm:ss");
            long end = System.currentTimeMillis() + 3000;
            while (System.currentTimeMillis() < end) {
                System.out.println(Thread.currentThread().getName() + " | " + LocalTime.now().format(f));
                try { Thread.sleep(500); } catch (InterruptedException e) { return; }
            }
        };

        Thread t1 = new Thread(job, "t1");
        Thread t2 = new Thread(job, "t2");
        t1.start(); t2.start();
        t1.join();  t2.join();
        System.out.println("Готово.");
    }
}
