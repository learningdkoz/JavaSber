package com.example.javasber.lw2.tasks;

public class Task8 {

    // ─── Animal hierarchy ───────────────────────────────────────────────────

    static abstract class Animal {
        protected final String name;
        protected final int age;

        Animal(String name, int age) {
            this.name = name;
            this.age = age;
        }

        abstract String sound();

        @Override
        public String toString() {
            return getClass().getSimpleName() + "{name='" + name + "', age=" + age + ", sound='" + sound() + "'}";
        }
    }

    static class Dog extends Animal {
        private final String breed;

        Dog(String name, int age, String breed) {
            super(name, age);
            this.breed = breed;
        }

        @Override public String sound() { return "Гав"; }

        public String getBreed() { return breed; }
    }

    static class Cat extends Animal {
        private final String foodType;

        Cat(String name, int age, String foodType) {
            super(name, age);
            this.foodType = foodType;
        }

        @Override public String sound() { return "Мяу"; }

        public String getFoodType() { return foodType; }
    }

    static class Bird extends Animal {
        private final boolean canFly;

        Bird(String name, int age, boolean canFly) {
            super(name, age);
            this.canFly = canFly;
        }

        @Override public String sound() { return "Чирик"; }

        public boolean canFly() { return canFly; }
    }

    // ─── Shape hierarchy ────────────────────────────────────────────────────

    static abstract class Shape {
        abstract double area();
        abstract double perimeter();

        @Override
        public String toString() {
            return String.format("%s: площадь=%.4f, периметр=%.4f",
                    getClass().getSimpleName(), area(), perimeter());
        }
    }

    static class Circle extends Shape {
        private final double radius;

        Circle(double radius) { this.radius = radius; }

        @Override public double area()      { return Math.PI * radius * radius; }
        @Override public double perimeter() { return 2 * Math.PI * radius; }
    }

    static class Square extends Shape {
        private final double side;

        Square(double side) { this.side = side; }

        @Override public double area()      { return side * side; }
        @Override public double perimeter() { return 4 * side; }
    }

    static class Triangle extends Shape {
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
    }

    // ─── main ───────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        System.out.println("=== Иерархия животных ===");
        Animal[] animals = {
            new Dog("Барбос", 3, "Лабрадор"),
            new Cat("Мурка", 5, "сухой корм"),
            new Bird("Кеша", 2, true)
        };
        for (Animal a : animals) System.out.println(a);

        System.out.println("\n=== Иерархия фигур ===");
        Shape[] shapes = {
            new Circle(5),
            new Square(4),
            new Triangle(3, 4, 5)
        };
        for (Shape s : shapes) System.out.println(s);
    }
}
