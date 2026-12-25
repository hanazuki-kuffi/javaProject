package oop_java.polymorphism.example3;

public class App {

    static void main(String[] args) {

        String name = "Катя";
        String newName = "Rer";

        System.out.println("Что " + name + " делает как работник: ");

        Employee employee = new SoftwareDeveloper(name);
        employee.work();
        System.out.println("Получает зарплату за месяц: " + employee.getSalary() + " тенге");


        System.out.println("\nЧто делает " + name + " делает как человек: ");
        Person person = new SoftwareDeveloper(newName);
        person.eat();
        person.sleep();

        System.out.println("\nЧто делает " + name + " как программист: ");
        SoftwareDeveloper softwareDeveloper = new SoftwareDeveloper(name);
        softwareDeveloper.doBug();
        softwareDeveloper.think();





    }
}
