package oop_java.abstraction.example2;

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

