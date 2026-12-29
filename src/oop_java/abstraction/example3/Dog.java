package oop_java.abstraction.example3;

public class Dog extends Pet {

    public Dog() {
        super("gaf gaf", 4);
    }

    public void bringStick() {
        System.out.println("Принёс палочку, как хороший мальчик!");
    }
}
