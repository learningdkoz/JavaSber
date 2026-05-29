package com.example.javasber.lw2.tasks;

public class Task6 {

    interface Shape {
        double area();
        double perimeter();
        String name();
    }

    static class Circle implements Shape {
        private final double radius;

        Circle(double radius) { this.radius = radius; }

        @Override public double area()      { return Math.PI * radius * radius; }
        @Override public double perimeter() { return 2 * Math.PI * radius; }
        @Override public String name()      { return "Круг (r=" + radius + ")"; }
    }

    static class Square implements Shape {
        private final double side;

        Square(double side) { this.side = side; }

        @Override public double area()      { return side * side; }
        @Override public double perimeter() { return 4 * side; }
        @Override public String name()      { return "Квадрат (a=" + side + ")"; }
    }

    static class Triangle implements Shape {
        private final double a, b, c;

        Triangle(double a, double b, double c) {
            this.a = a; this.b = b; this.c = c;
        }

        @Override
        public double area() {
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        @Override public double perimeter() { return a + b + c; }
        @Override public String name()      { return "Треугольник (" + a + ", " + b + ", " + c + ")"; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Square(4),
            new Triangle(3, 4, 5)
        };

        for (Shape s : shapes) {
            System.out.printf("%s:%n  Площадь: %.4f, Периметр: %.4f%n", s.name(), s.area(), s.perimeter());
        }
    }
}
