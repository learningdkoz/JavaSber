package com.example.javasber.lw3.tasks;

// Задание 8. Полная реализация однонаправленного списка (итеративные + рекурсивные методы)
public class Task8 {

    static class Node {
        int value;
        Node next;
        Node(int value, Node next) { this.value = value; this.next = next; }
    }

    static class MyLinkedList {
        Node head;

        // ── Итеративные методы ──────────────────────────────────────────────

        void createHead(int[] values) {
            head = null;
            for (int v : values) head = new Node(v, head);
        }

        void createTail(int[] values) {
            head = null;
            Node tail = null;
            for (int v : values) {
                Node node = new Node(v, null);
                if (tail == null) { head = tail = node; }
                else { tail.next = node; tail = node; }
            }
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            for (Node cur = head; cur != null; cur = cur.next) {
                sb.append(cur.value);
                if (cur.next != null) sb.append(" -> ");
            }
            return sb.append("]").toString();
        }

        void addFirst(int value) {
            head = new Node(value, head);
        }

        void addLast(int value) {
            Node node = new Node(value, null);
            if (head == null) { head = node; return; }
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = node;
        }

        void insert(int k, int value) {
            if (k == 0) { addFirst(value); return; }
            Node cur = head;
            for (int i = 0; i < k - 1 && cur != null; i++) cur = cur.next;
            if (cur == null) throw new IndexOutOfBoundsException("Позиция " + k + " вне диапазона");
            cur.next = new Node(value, cur.next);
        }

        void removeFirst() {
            if (head != null) head = head.next;
        }

        void removeLast() {
            if (head == null) return;
            if (head.next == null) { head = null; return; }
            Node cur = head;
            while (cur.next.next != null) cur = cur.next;
            cur.next = null;
        }

        void remove(int k) {
            if (k == 0) { removeFirst(); return; }
            Node cur = head;
            for (int i = 0; i < k - 1 && cur.next != null; i++) cur = cur.next;
            if (cur.next != null) cur.next = cur.next.next;
        }

        // ── Рекурсивные методы ──────────────────────────────────────────────

        void createHeadRec(int[] values) {
            head = null;
            createHeadRec(values, 0);
        }

        private void createHeadRec(int[] values, int i) {
            if (i >= values.length) return;
            createHeadRec(values, i + 1);
            head = new Node(values[i], head);
        }

        void createTailRec(int[] values) {
            head = createTailRec(values, 0);
        }

        private Node createTailRec(int[] values, int i) {
            if (i >= values.length) return null;
            return new Node(values[i], createTailRec(values, i + 1));
        }

        String toStringRec() {
            return "[" + toStringRec(head) + "]";
        }

        private String toStringRec(Node node) {
            if (node == null) return "";
            if (node.next == null) return String.valueOf(node.value);
            return node.value + " -> " + toStringRec(node.next);
        }
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5};

        MyLinkedList list = new MyLinkedList();

        System.out.println("── Итеративные методы ──");
        list.createTail(data);
        System.out.println("createTail:    " + list);

        list.createHead(data);
        System.out.println("createHead:    " + list);

        list.createTail(data);
        list.addFirst(0);
        System.out.println("addFirst(0):   " + list);

        list.addLast(6);
        System.out.println("addLast(6):    " + list);

        list.insert(3, 99);
        System.out.println("insert(3,99):  " + list);

        list.removeFirst();
        System.out.println("removeFirst:   " + list);

        list.removeLast();
        System.out.println("removeLast:    " + list);

        list.remove(2);
        System.out.println("remove(2):     " + list);

        System.out.println("\n── Рекурсивные методы ──");
        list.createHeadRec(data);
        System.out.println("createHeadRec: " + list.toStringRec());

        list.createTailRec(data);
        System.out.println("createTailRec: " + list.toStringRec());
    }
}
