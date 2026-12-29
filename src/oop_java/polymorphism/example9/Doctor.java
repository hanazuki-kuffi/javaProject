package oop_java.polymorphism.example9;

public class Doctor {

    public void Cat() {
        System.out.println("Пациент здоров!");
    }

    public void healLion(Lion lion) {
        System.out.println("Лев здоров");
    }

    public void healTiger(Tiger tiger) {
        System.out.println("Тигр здоров");
    }

    public void healCheetah(Cheetah cheetah) {
        System.out.println("Гепард здоров");
    }
}
