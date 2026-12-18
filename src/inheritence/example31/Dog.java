package inheritence.example31;

public class Dog extends Wolf{

    public static void behaviorIfMeetHuman() {
        System.out.println("Радостно вилять хвостом.");
    }

    public static void main(String[] args) {

        Wolf dog1 = new Dog();
        dog1.behaviorIfMeetHuman();

        Dog dog2 = new Dog();
        dog2.behaviorIfMeetHuman();

    }
}
