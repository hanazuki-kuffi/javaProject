package oop_java.inheritence.abstraction.example1.example3;

public class Hamster extends Pet{

    public Hamster() {
        super("hamster");
    }

    public void hideFood() {
        System.out.println("Вся еда — в щёчках!");
    }
}
