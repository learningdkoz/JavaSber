package com.example.javasber.lw6.tasks;

// Задание 4. 10 потоков, каждый выводит свой номер.
public class Task4 {
    public static void main(String[] args) throws InterruptedException {
        Thread[] ts = new Thread[10];
        for (int i = 0; i < 10; i++) {
            final int idx = i + 1;
            ts[i] = new Thread(() -> System.out.println("Поток #" + idx), "T" + idx);
            ts[i].start();
        }
        for (Thread t : ts) t.join();
        System.out.println("Все 10 потоков завершены.");
    }
}
