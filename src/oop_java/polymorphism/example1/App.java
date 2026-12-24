package oop_java.polymorphism.example1;

public class App {
    static void main(String[] args) {

        Openable can = new Can();
        can.open();

        Openable window = new Window();
        window.open();

    }
}
