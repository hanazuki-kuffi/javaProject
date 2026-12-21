package oop_java.inheritence.abstraction.example1;

import classses_and_objects.example_1.example_2.TakeTwo;

public abstract class Amphibian {

    public void eat() {
        System.out.println("Кушаю насекомых");
    }

    public abstract void move();
}

class Frog extends Amphibian {

    @Override
    public void move() {
        System.out.println("Я передвигаюсь по суше прыжками.");
    }
}

class Toad extends Amphibian {

    @Override
    public void move() {
        System.out.println("Я важно хожу.");
    }
}

class main {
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
