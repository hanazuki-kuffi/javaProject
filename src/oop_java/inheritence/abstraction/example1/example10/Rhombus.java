package oop_java.inheritence.abstraction.example1.example10;

public class Rhombus extends Parallelogram {

    private final double h;

    public Rhombus(double a, double h) {
        this.h = h;
        super(a, h);
    }

    public double getH() {
        return h;
    }
    @Override
    public double getArea() {
        return getA() * getH();
    }
}
