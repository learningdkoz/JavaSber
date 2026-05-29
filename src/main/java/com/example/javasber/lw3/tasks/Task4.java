package com.example.javasber.lw3.tasks;

// Задание 4. Пример 1 из раздела 2: создание однонаправленного списка и вывод элементов
public class Task4 {

    static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        // Вариант 1: список строится от хвоста — каждый новый узел становится новой головой
        Node head = null;
        for (int i = 5; i >= 1; i--) {
            head = new Node(i, head);
        }

        System.out.print("Список (вариант 1, от хвоста): ");
        for (Node cur = head; cur != null; cur = cur.next) {
            System.out.print(cur.value + (cur.next != null ? " -> " : ""));
        }
        System.out.println();

        // Вариант 2: список строится с помощью указателя на хвост
        Node head2 = null, tail2 = null;
        for (int i = 1; i <= 5; i++) {
            Node node = new Node(i, null);
            if (tail2 == null) {
                head2 = tail2 = node;
            } else {
                tail2.next = node;
                tail2 = node;
            }
        }

        System.out.print("Список (вариант 2, через tail):  ");
        for (Node cur = head2; cur != null; cur = cur.next) {
            System.out.print(cur.value + (cur.next != null ? " -> " : ""));
        }
        System.out.println();
    }
}
