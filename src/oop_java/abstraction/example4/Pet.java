package oop_java.abstraction.example4;

public class Pet extends Animal {

    @Override
    public void eat() {
        System.out.println("Кушаю еду, которую даёт мне хозяин!");
    }

    public void playWithToy() {
        System.out.println("играть с игрушкой");
    }
 }
