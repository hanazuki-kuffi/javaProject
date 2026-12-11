package inheritence.example19;

public class Main {

//    static final int MAX_STUDENT_IN_THE_GROUP = 30;

    public static void main(String[] args) {

//         final String planet;
//
//         planet = "Earth";

//        System.out.println(MAX_STUDENT_IN_THE_GROUP);

//        summary();

//        name();

        Season season = Season.SUMMER;
        System.out.println(season.name());


    }

    public enum Season {

        WINTER,
        SPRING,
        SUMMER,
        AUTUMN;

    }

//    public static void printSeasons() {
//        for (Season currentSeason : Season.values()) {
//            System.out.println(currentSeason);
//        }
//    }

    public static void  summary() {

        int a = Integer.max(5, 7);
        int b = Math.max(3, 9);
        int radius = 3;

        double area = Math.PI * radius * radius;

        System.out.println(a);
        System.out.println(b);
        System.out.println(area);

    }




}
