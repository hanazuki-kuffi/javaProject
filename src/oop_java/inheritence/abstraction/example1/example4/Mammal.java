package oop_java.inheritence.abstraction.example1.example4;

public class Mammal extends Animal{

    @Override
    public void eat() {
        System.out.println("Кушаю еду, которую раздобуду сам!");
    }

    public void feedWithMilk() {
        System.out.println("кормить потомство молоком");
    }
}
