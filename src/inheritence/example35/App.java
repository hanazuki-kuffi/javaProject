package inheritence.example35;

public class App {

    public static void tryToCrossStreet(TrafficLight light) {

        if (light.equals(TrafficLight.GREEN)) {
            System.out.println("Переходите дорогу!");
        }
        else {
            System.out.println("Ждите!");
        }
    }

    static void main(String[] args) {
        tryToCrossStreet(null);
    }
}
