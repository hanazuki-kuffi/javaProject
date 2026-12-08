package inheritence.example16;

import java.util.List;

public class Forest {

    private static String season;

    public static String getSeason() {
        return getSeason();
    }

    public static String setSeason(String newSeason) {
        season = newSeason;

        if (season.equals("зима")) {
            return MountainHare.setColor("белый");
        } else {
            return MountainHare.setColor("серо-рыжий");
        }
    }

    public void printHares(List<MountainHare> list) {
        for (MountainHare hare : list) {
            System.out.println(hare);
        }
    }
}
