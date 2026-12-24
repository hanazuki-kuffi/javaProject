package oop_java.inheritence.abstraction.example1.example8;

public class Cat implements Mammal, Pet {

    @Override
    public void eat() {
        System.out.println("Люблю покушать рыбку.");
    }

    @Override
    public void giveMilk() {
        System.out.println("Кормлю котят молоком.");
    }

    @Override
    public int getPawsCount() {
        return 4;
    }

    @Override
    public void makeNoise() {
        System.out.println("Мяу!");
    }

    @Override
    public void play() {
        System.out.println("Играю с мячиком.");
    }
}
