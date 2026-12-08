package inheritence.example17;

public class Bird {

    static int numberOfWings = 2;

    public static int getNumberOfWings() {
        return numberOfWings;
    }

    public static int count = 0;

    Bird() {
        count++;
        System.out.println("Количество созданных объектов: " + count);
    }
}
