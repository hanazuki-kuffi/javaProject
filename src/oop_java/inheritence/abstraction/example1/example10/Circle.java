package oop_java.inheritence.abstraction.example1.example10;

public class Circle implements Figure {

    private final double r;

    public Circle(double r) {
        this.r = r;
    }

    @Override
    public double getArea() {
        return Math.PI * r * r;
    }
}
