package oop_java.polymorphism.example7;

public class Practice {

    static void main(String[] args) {
        int i = 100;
        // Будет вызван метод valueOf(int i)
        System.out.println(String.valueOf(i));

        double d = 100;
        // Будет вызван метод valueOf(double d)
        // Это можно заметить по выводу значения - оно будет отличаться от вывода переменной i
        System.out.println(String.valueOf(d));

        boolean b = true;
        // Будет вызван метод valueOf(boolean b)
        System.out.println(String.valueOf(b));

        Boolean o = null;
        // Будет вызван метод valueOf(Object obj), т.к. Boolean - это объект
        System.out.println(String.valueOf(o));
    }
}
