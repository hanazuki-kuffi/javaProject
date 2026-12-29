package oop_java.abstraction.example5;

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

        if (index >= 0 && index < notes.size() ) {
            notes.remove(index);
            System.out.println("Заметка успешно удалена!");
        }

        else {
            System.out.println("Неверный индекс для удаления заметки");
        }
    }
}
