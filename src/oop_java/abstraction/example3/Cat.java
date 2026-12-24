package oop_java.abstraction.example3;

public class Cat extends Pet {

    public Cat(String voice) {
        super(voice);
    }

    public void catchMouse() {
        System.out.println("I catch mouse 🐭");
    }
}
