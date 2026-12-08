package inheritence.example16;

import java.util.List;

public class App {
    public static void main(String[] args) {

        Forest forest = new Forest();

        List<MountainHare> hares = List.of(
                new MountainHare(4, 4.4, 120),
                new MountainHare(7, 3.6, 150),
                new MountainHare(1, 2.3, 100)
        );

        System.out.println("В лесу лето!");
        Forest.setSeason("лето");

        System.out.println("Список зайцев:");
        forest.printHares(hares);

        System.out.println("В лесу зима!");
        Forest.setSeason("зима");

        System.out.println("Список зайцев:");
        forest.printHares(hares);
    }

}
