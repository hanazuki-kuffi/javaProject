package oop_java.inheritence.abstraction.example1.example10;

public class Rectangle extends Parallelogram {

    public Rectangle(double a, double b) {
        super(a, b);
    }

    @Override
    public double getArea() {
        return getA() * getB();

    }
}
