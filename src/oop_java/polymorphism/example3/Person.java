package oop_java.polymorphism.example3;

public class Person {

    private final String name;

    public Person(String name) {
        this.name = name;
    }


    void eat() {
        System.out.println("Обедает в кафе.");
    }

    void sleep() {
        System.out.println("Крепко спит всю ночь.");
    }
}
