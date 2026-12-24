package oop_java.inheritence.abstraction.example1.example7;

public class Seagull implements Flyable, WaterFowl, Hunter  {


    @Override
    public void fly() {
        System.out.println("Парю над морем!");
    }

    @Override
    public void land() {
        System.out.println("Мягкая посадка.");
    }

    @Override
    public void swim() {
        System.out.println("Качаюсь на волнах!");
    }

    @Override
    public void hunt() {
        System.out.println("Ловлю рыбку.");
    }
}
