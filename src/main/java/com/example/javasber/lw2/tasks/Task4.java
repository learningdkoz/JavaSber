package com.example.javasber.lw2.tasks;

public class Task4 {

    static class Person {
        private String name;
        private int age;
        private String gender;

        Person(String name, int age, String gender) {
            this.name = name;
            this.age = age;
            this.gender = gender;
        }

        public String getName()   { return name; }
        public int    getAge()    { return age; }
        public String getGender() { return gender; }

        public void setName(String name)     { this.name = name; }
        public void setAge(int age)          { this.age = age; }
        public void setGender(String gender) { this.gender = gender; }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + ", gender='" + gender + "'}";
        }
    }

    public static void main(String[] args) {
        Person p1 = new Person("Иван", 25, "мужской");
        Person p2 = new Person("Мария", 30, "женский");

        System.out.println(p1);
        System.out.println(p2);

        p1.setAge(26);
        System.out.println("После изменения возраста: " + p1);
    }
}
