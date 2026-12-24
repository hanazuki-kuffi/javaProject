package oop_java.abstraction.example10;

public class Rectangle extends Parallelogram {

    public Rectangle(double a, double b) {
        super(a, b);
    }

    @Override
    public double getArea() {
        return getA() * getB();

    }
}
