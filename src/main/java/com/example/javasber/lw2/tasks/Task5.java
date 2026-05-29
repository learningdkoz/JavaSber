package com.example.javasber.lw2.tasks;

public class Task5 {

    static class Rectangle {
        private double length;
        private double width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        public double getLength() { return length; }
        public double getWidth()  { return width; }

        public void setLength(double length) { this.length = length; }
        public void setWidth(double width)   { this.width = width; }

        public double area()      { return length * width; }
        public double perimeter() { return 2 * (length + width); }

        @Override
        public String toString() {
            return "Rectangle{length=" + length + ", width=" + width + "}";
        }
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5.0, 3.0);
        Rectangle r2 = new Rectangle(10.0, 4.5);

        for (Rectangle r : new Rectangle[]{r1, r2}) {
            System.out.println(r);
            System.out.printf("  Площадь: %.2f, Периметр: %.2f%n", r.area(), r.perimeter());
        }
    }
}
