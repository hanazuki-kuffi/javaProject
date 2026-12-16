package inheritence.example24;

public class TransactionValidator {

    static final int MIN_AMOUNT = 100;
    static final int MAX_AMOUNT = 100_000;

    public static boolean isValidAmount(int sum) {

        if (sum < MIN_AMOUNT) {
            System.out.println("Минимальная сумма перевода: " + MIN_AMOUNT + " тг. Попробуйте ещё раз!");
        } else if (sum > MAX_AMOUNT){
            System.out.println("Максимальная сумма перевода: " + MAX_AMOUNT + " тг. Попробуйте ещё раз!");
        }
        return true;
    }
}
