package oop_java.abstraction.example10;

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
