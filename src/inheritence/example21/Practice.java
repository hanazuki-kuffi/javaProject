package inheritence.example21;

import java.util.ArrayList;
import java.util.Arrays;


public class Practice {

    private ArrayList<String> names;

    public ArrayList<String> getNames() {
        return names;
    }

    public void setNames(ArrayList<String> names) {
        if (this.names != null) {
            throw new IllegalStateException("'names' уже заданы, менять нельзя!");
        }
        this.names = names;
    }

    static void main(String[] args) {

        Practice practice = new Practice();

        ArrayList<String> names = new ArrayList<>();
        names.add("Ali");
        names.add("Kuffy");
        names.add("Luffy");

        practice.setNames(names);
        System.out.println(practice.getNames());

        practice.getNames();
        practice.setNames(new ArrayList<>());
        practice.setNames(new ArrayList<>());





//        System.out.println(names);


//        System.out.println(names);




    }




}
