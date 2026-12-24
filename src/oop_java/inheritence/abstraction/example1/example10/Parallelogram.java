package oop_java.inheritence.abstraction.example1.example10;

public abstract class Parallelogram implements Figure {

    private final double a;
    private final double b;

    public Parallelogram(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public abstract double getArea();

}
