package com.example.javasber.lw3.tasks;

import java.util.Arrays;

// Задание 7. Два способа создания однонаправленного списка: с головы и с хвоста
public class Task7 {

    static class Node {
        int value;
        Node next;
        Node(int value, Node next) { this.value = value; this.next = next; }
    }

    static String listToString(Node head) {
        StringBuilder sb = new StringBuilder("[");
        for (Node cur = head; cur != null; cur = cur.next) {
            sb.append(cur.value);
            if (cur.next != null) sb.append(" -> ");
        }
        return sb.append("]").toString();
    }

    // Способ 1: ввод с головы — каждый новый узел становится новой головой (результат перевёрнут)
    static Node createFromHead(int[] values) {
        Node head = null;
        for (int v : values) head = new Node(v, head);
        return head;
    }

    // Способ 2: ввод с хвоста — каждый новый узел добавляется в конец (порядок сохранён)
    static Node createFromTail(int[] values) {
        Node head = null, tail = null;
        for (int v : values) {
            Node node = new Node(v, null);
            if (tail == null) { head = tail = node; }
            else { tail.next = node; tail = node; }
        }
        return head;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5};

        Node fromHead = createFromHead(values);
        Node fromTail = createFromTail(values);

        System.out.println("Входные данные:      " + Arrays.toString(values));
        System.out.println("С головы (reversed): " + listToString(fromHead));
        System.out.println("С хвоста (ordered):  " + listToString(fromTail));
    }
}
