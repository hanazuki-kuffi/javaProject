package oop_java.inheritence.abstraction.example1.example8;

public class App {

    public static void main(String[] args) {
        Pet pet = new Cat();
        pet.play();
        pet.eat();
        Mammal mammal = new Cat();
        mammal.giveMilk();
        mammal.eat();
        Animal animal = new Cat();
        animal.eat();
    }
}
