package inheritence.example23;

public class Cake {

    private final String name;
    private double weightInGrams;
    private final double pricePerKg;

    public Cake(String name, double weightInGrams, double pricePerKg) {
        this.name = name;
        this.weightInGrams = weightInGrams;
        this.pricePerKg = pricePerKg;

        System.out.println("Готов новый торт: " + name);
    }

    public String getName() {
        return name;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    public double getPricePerKg() {
        return pricePerKg;
    }



    // узнать цену кусочка по его весу:
    public void getPiecePrice(double pieceWeight) {
        double price = (pricePerKg / 5000) * pieceWeight;

        System.out.println("Цена за этот кусочек: " + price + " тенге.");
    }

    // определяет, достаточно ли торта для покупки; и если да, то уменьшает вес:
    public void cutPiece(double pieceWeight) {
        if (weightInGrams == 0) {
            System.out.println("К сожалению, этот торт уже закончился.");
        }
        if (weightInGrams < pieceWeight) {
            System.out.println("Пожалуйста, выберите кусочек поменьше.");
        }

        weightInGrams = weightInGrams - pieceWeight;

        System.out.println("Приятного аппетита!");
    }

}
