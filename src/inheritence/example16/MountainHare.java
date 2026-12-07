package inheritence.example16;

public class MountainHare {

    private static String color;
    private static String season;
    private int age;
    private int weight;
    private double jumpLength;

    public MountainHare(int age, int weight, double jumpLength) {
        this.age = age;
        this.weight = weight;
        this.jumpLength = jumpLength;
    }

    public int getAge() {
        return age;
    }

    public int getWeight() {
        return weight;
    }

    public double getJumpLength() {
        return jumpLength;
    }
}
