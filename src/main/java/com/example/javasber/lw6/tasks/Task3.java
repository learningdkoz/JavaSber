package com.example.javasber.lw6.tasks;

// Задание 3. Два потока выводят 1..10: один чётные, другой нечётные.
// Синхронизация на общем мониторе: wait/notifyAll.
public class Task3 {
    static final Object lock = new Object();
    static int number = 1;
    static final int LIMIT = 10;

    public static void main(String[] args) throws InterruptedException {
        Thread odd = new Thread(() -> printer(true), "odd");
        Thread even = new Thread(() -> printer(false), "even");
        odd.start(); even.start();
        odd.join();  even.join();
    }

    static void printer(boolean wantOdd) {
        synchronized (lock) {
            while (number <= LIMIT) {
                boolean myTurn = (number % 2 == 1) == wantOdd;
                if (!myTurn) {
                    try { lock.wait(); } catch (InterruptedException e) { return; }
                } else {
                    System.out.println(Thread.currentThread().getName() + ": " + number);
                    number++;
                    lock.notifyAll();
                }
            }
            lock.notifyAll();
        }
    }
}
