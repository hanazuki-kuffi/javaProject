package inheritence.example16;

import java.util.List;

public class Forest {

    private static String season;

    public static String getSeason() {
        return season;
    }

    public static void setSeason(String newSeason) {
        season = newSeason;

        if (season.equals("зима")) {
             MountainHare.setColor("белый");
        } else {
             MountainHare.setColor("серо-рыжий");
        }
    }

    public static void printHares(List<MountainHare> list) {
        for (MountainHare hare : list) {
            System.out.println(hare);
        }
    }
}
