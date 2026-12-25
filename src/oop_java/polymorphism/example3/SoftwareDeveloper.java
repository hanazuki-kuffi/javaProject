package oop_java.polymorphism.example3;

public class SoftwareDeveloper extends Person implements Employee {

    public SoftwareDeveloper(String name) {
        super(name);
    }

    @Override
    public void work() {
        System.out.println("Выполняет свою работу - пишет код весь день.");
    }

    @Override
    public double getSalary() {
        return 1_500_000.0;
    }

    public void doBug() {
        System.out.println("Ищет ошибки в коде.");
    }

    void think() {
        System.out.println("Обдумывает решение задачи.");
    }
}
