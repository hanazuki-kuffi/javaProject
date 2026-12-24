package oop_java.polymorphism.example1;

public class Window implements Openable{

    @Override
    public void open() {
        System.out.println("Чтобы открыть окно, нужно повернуть ручку.");
    }
}
