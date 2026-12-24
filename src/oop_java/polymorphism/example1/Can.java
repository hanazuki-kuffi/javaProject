package oop_java.polymorphism.example1;

public class Can implements Openable{

    @Override
    public void open() {
        System.out.println("Чтобы открыть жестяную банку, нужно потянуть кольцо-ключ.");
    }
}
