package oop_java.abstraction.example5;

public class App {

    public static void main(String[] args) {

        CalendarApp noteBook = new CalendarApp();
        noteBook.addNote("Зайти в магазин после работы.");
        noteBook.addNote("Позвонить маме.");

        noteBook.deleteNote(0);

    }
}
