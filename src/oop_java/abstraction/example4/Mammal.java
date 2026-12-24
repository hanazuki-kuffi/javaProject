package oop_java.abstraction.example4;

public class Mammal extends Animal{

    @Override
    public void eat() {
        System.out.println("Кушаю еду, которую раздобуду сам!");
    }

    public void feedWithMilk() {
        System.out.println("кормить потомство молоком");
    }
}
