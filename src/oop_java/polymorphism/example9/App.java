package oop_java.polymorphism.example9;

public class App {

    static void main(String[] args) {

        Lion lion = new Lion();
        Tiger tiger = new Tiger();
        Cheetah cheetah = new Cheetah();
        Doctor doctorAibolit = new Doctor();

        doctorAibolit.healCat(lion);
        doctorAibolit.healCat(tiger);
        doctorAibolit.healCat(cheetah);
    }
}
