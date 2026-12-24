package oop_java.abstraction.example7;

public class Duck implements Flyable, WaterFowl {


    @Override
    public void fly() {
        System.out.println("Лечу над камышами!");
    }

    @Override
    public void land() {
        System.out.println("Смешно сажусь на воду.");
    }

    @Override
    public void swim() {
        System.out.println("Плаваю в пруду!");
    }
}
