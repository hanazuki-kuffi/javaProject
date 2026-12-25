package oop_java.polymorphism.example5;

import oop_java.inheritence.example21.Practice;

public class App {
    static void main(String[] args) {

        Printer printer = new Printer();

        printer.print(1);
        printer.print("flower moon");
        printer.print(printer);
        printer.print(100L);
    }
}
