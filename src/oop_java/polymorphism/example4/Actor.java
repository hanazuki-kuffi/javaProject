package oop_java.polymorphism.example4;

public class Actor {

    public void play() {
        System.out.println("Актёр вышел на сцену и начал монолог: " + "\"" + this.sayLine() + "\"");
    }

    public String sayLine() {
        return "Провала прошу, провала.";
    }
}
