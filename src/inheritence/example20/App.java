package inheritence.example20;

public class App {

    public static void main(String[] args) {

        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();

        a.increment();
        a.increment();

        b.increment();

        System.out.println(a.own); // поле зависима от объекта
        System.out.println(b.own); // поле зависима от объекта
        System.out.println(c.own); // поле зависима от объекта
        System.out.println(Counter.total);// поле зависима от класса
    }
}
