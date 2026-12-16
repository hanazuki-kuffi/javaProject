package inheritence.example29;

public class Ticket {

    final int price;
    final String route;

    public Ticket(int price, String route) {
        this.price = price;
        this.route = route;
    }

    public int getPrice() {
        return price;
    }

    public String getRoute() {
        return route;
    }

    /// сеттер для final-поля писать бессмысленно: он никогда не скомпилируется. Правильный вариант для такого класса: не делать сеттера вообще.
//    public void setPrice(int price) {
//        this.price = price;
//    }
}
