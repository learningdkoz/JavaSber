package com.example.javasber.lw6.tasks;

// Задание 2. Поток выводит числа 1..10 с задержкой между выводами.
// В оригинале — по 1 секунде; здесь сокращено до 150 мс.
public class Task2 {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
                try { Thread.sleep(150); } catch (InterruptedException e) { return; }
            }
        }, "counter");
        t.start();
        t.join();
    }
}
