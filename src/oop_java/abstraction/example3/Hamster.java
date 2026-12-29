package oop_java.abstraction.example3;

public class Hamster extends Pet{

    public Hamster() {
        super("hamster", 4);
    }

    public void hideFood() {
        System.out.println("Вся еда — в щёчках!");
    }
}
