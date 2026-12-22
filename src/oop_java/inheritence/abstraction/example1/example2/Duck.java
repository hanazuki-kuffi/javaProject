package oop_java.inheritence.abstraction.example1.example2;

public abstract class Duck {
    protected String name;

    public Duck(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void quack() {

        System.out.println("Кря!");
    }

    public void swim() {
        System.out.println("Да, я умею плавать!");
    }
}
