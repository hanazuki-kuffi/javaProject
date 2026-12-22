package oop_java.inheritence.abstraction.example1.example2;

public class FlyingDuck extends Duck {

    public FlyingDuck() {
        super("Я утка");
    }

    public void fly() {

        System.out.println("Лечу куда хочу.");
    }

    public void eat() {
        System.out.println("Обычно кушаю разные семена, но иногда нахожу хлебушек.");
    }

}

