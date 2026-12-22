package oop_java.inheritence.abstraction.example1;

import classses_and_objects.example_1.example_2.TakeTwo;

public abstract class Amphibian {

    protected String color;

//    public abstract String getColor();

    public String getColor() {
        return color;
    }

    public Amphibian(String color) {
        this.color = color;
    }

    public void eat() {

        System.out.println("Кушаю насекомых");
    }

    public abstract void move();
}

class Frog extends Amphibian {

    public Frog() {
        super("Green");
    }


    @Override
    public void move() {
        System.out.println("Я передвигаюсь по суше прыжками.");
    }

    @Override
    public String getColor() {
        return color;
    }
}

class Toad extends Amphibian {

    public Toad() {
        super("Brown");
    }

    @Override
    public String getColor() {
        return color;
    }

    @Override
    public void move() {

        System.out.println("Я важно хожу.");
    }
}

class Main {
    static void main(String[] args) {
//        Amphibian amphibian = new Amphibian(); // Amphibian is abstract; cannot be instantiated

        Frog frog = new Frog();
        System.out.println("Привет! Я - зелёная лягушка");
        frog.move();

        Toad toad = new Toad();
        System.out.println("Привет! Я - коричневая жаба");
        toad.move();
    }
}
