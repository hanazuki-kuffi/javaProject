package inheritence.example30;

public class Registration {

    static final int PHONE_LENGTH = 11;
    static final int MIN_PASSWORD_LENGTH = 8;
    static final int MAX_FILE_SIZE = 10 * 1024 * 1024;

     static boolean isAllowed(long sizeInBytes) {

         return sizeInBytes <= MAX_FILE_SIZE;
     }

    static void main(String[] args) {

//        Registration registration  = new Registration();
//        registration.validateCredentials("123", "qwety2134");
        System.out.println(isAllowed(5 * 1024 * 1024));
        System.out.println(isAllowed(15 * 1024 * 1024));
    }

    public void validateCredentials(String phone, String password) {
        if (phone.length() != PHONE_LENGTH) {
            System.out.println("Введите номер в формате 7xxxxxxxxxxx, где x - любая цифра.");
        }
        if (password.length() < MIN_PASSWORD_LENGTH) {
            System.out.println("Минимальная длина пароля: " + MIN_PASSWORD_LENGTH +  " знаков.");

        }
    }
}
