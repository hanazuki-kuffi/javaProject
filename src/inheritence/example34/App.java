package inheritence.example34;

public class App {

    static void main(String[] args) {

        for (VisaType type : VisaType.values()) {
            System.out.println(type.name() + " -> " + type);
        }
    }
}

enum VisaType {

    CLASSIC, GOLD, PLATINUM;

    @Override
    public String toString() {

        switch (this) {

            case CLASSIC:
                return "Classic";
            case GOLD:
                return "Gold";
            case PLATINUM:
                return "Platinum";
        }
        return "";
    }
}
