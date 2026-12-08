package inheritence.example16;

public class MountainHare {

    private static String color;
    private int age;
    private double weight;
    private int jumpLength;

    public MountainHare(int age, double weight, int jumpLength) {
        this.age = age;
        this.weight = weight;
        this.jumpLength = jumpLength;
    }

    public static String setColor(String color) {

        return MountainHare.color = color;
    }


    @Override
    public String toString() {
        return "Заяц-беляк: " +
                "age = " + age + ", " +
                "weight = " + weight  +  ", " +
                "jumpLength = " + jumpLength + ", " +
                "color = " + color + ".";

    }

}
