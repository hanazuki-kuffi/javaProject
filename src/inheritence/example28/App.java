package inheritence.example28;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class App {

    String mapLink = "https://recyclemap.kz/";
//
//    public static final List<RecyclableMaterial> materials = getMaterials();
//    public static final Map<MaterialType, String> containers = getContainers();

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        printMenu();

        String commandValue = scanner.nextLine();

        if (commandValue == "MAP") {
            App app = new App();
            System.out.println(app.mapLink);
        }
        else if (commandValue == "RECYCLABILITY") {
            System.out.println("Введите код переработки: ");
            int codeResyclability = scanner.nextInt();

        }

    }

    public static void printMenu() {
        System.out.println("Введите одну из команд: ");
        System.out.println(ChatCommand.MAP + " - посмотреть карту с пунктами приёма вторсырья.");
        System.out.println(ChatCommand.RECYCLABILITY + " - проверить по коду на упаковке, подходит ли материал для переработки.");
        System.out.println(ChatCommand.BONUS + " - рассчитать количество бонусных баллов.");

    }

}
