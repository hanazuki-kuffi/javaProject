package oop_java.inheritence.abstraction.example1.example10;

public class Square extends Rectangle {

    private final double a;

    public Square(double a) {
        this.a = a;
        super(a, a);
    }

    public double getAA() {
        return a;
    }

    @Override
    public double getArea() {
        return getA() * getAA();
    }
}
