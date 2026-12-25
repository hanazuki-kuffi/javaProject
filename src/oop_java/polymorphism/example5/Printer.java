package oop_java.polymorphism.example5;

public class Printer {

    public void print(int i) {
        System.out.println( i + " -  это число");
    }

    public void print(String str) {
        System.out.println(str + " - это строка");
    }

    public void print(Object obj) {
        System.out.println(obj.toString() + " - это объект");
    }

    @Override
    public String toString() {
        return "Я - объект принтера";
    }
}
