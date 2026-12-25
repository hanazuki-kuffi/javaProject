package oop_java.polymorphism.example6;

public class MobileNumber {

    Phone mobileNumber = new Phone("77715856891");


    public final void sendSms(String targetNumber, String messageText) {
        System.out.println("Отправляем сообщение " + messageText + " по номеру " + targetNumber);
    }
}
