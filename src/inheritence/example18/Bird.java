package inheritence.example18;

public class Bird {

    static int  count = 0;
//    int  count = 0;


    public Bird() {
        count++;
        System.out.println("число созданных объектов: " + count);
    }
}
