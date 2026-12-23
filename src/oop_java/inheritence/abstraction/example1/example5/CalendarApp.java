package oop_java.inheritence.abstraction.example1.example5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CalendarApp implements NoteBook {

    List<String> notes = new ArrayList<>();

    @Override
    public void addNote(String note) {
        notes.add(note);
        System.out.println("The note added successfully ☺️");
    }

    @Override
    public void deleteNote(int index) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите индекс для удаление заметки из списка: ");
        int userChoice = scanner.nextInt();

        if (index != userChoice) {
            System.out.println("Неверный индекс для удаления заметки");
        }
        else {
            notes.remove(index);
            System.out.println("Заметка успешно удалена!");
        }
    }
}
