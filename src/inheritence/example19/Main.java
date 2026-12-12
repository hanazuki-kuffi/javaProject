package inheritence.example19;

public class Main {

//    static final int MAX_STUDENT_IN_THE_GROUP = 30;

//    private static String greeting = "Hello";
    String greeting = "Hello";

    public static void main(String[] args) {

        final int year;
        year = 1995;
//        year = 2004; //java: variable year might already have been assigned



//         final String planet;
//         planet = "Earth";
//        System.out.println(MAX_STUDENT_IN_THE_GROUP);
//        summary();
//        name();
//        Season season = Season.SUMMER;
//        System.out.println(season.name());
//        System.out.println(getGreeting());

//        Main main = new Main();
//        System.out.println(main.greeting);
//
//        Main main = new Main();
//        System.out.println(main.square(5));

//        square(5); // java: non-static method square(int) cannot be referenced from a static context

        System.out.println(isWeekend(DayOfWeek.SATURDAY));
        System.out.println(isWeekend(DayOfWeek.MONDAY));


    }
    enum DayOfWeek {

        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY,
        SUNDAY;
    }
    static boolean isWeekend(DayOfWeek day) {

        if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
            return true;
        }
        return false;
    }

//    public static String getGreeting() {
//        return greeting;
//    }

    int square(int x) {
        int squareNum = x * x;
        return squareNum;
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
