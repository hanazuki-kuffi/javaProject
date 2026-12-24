package oop_java.inheritence.abstraction.example1.example3;

public class Cat extends Pet {

    public Cat(String voice) {
        super(voice);
    }

    public void catchMouse() {
        System.out.println("I catch mouse 🐭");
    }
}
