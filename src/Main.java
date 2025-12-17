import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Map<Address, Integer> costPerAddress = new HashMap<>();
        int deliverySum = 0;

        costPerAddress.put(new Address("Россия", "Казань"), 200);
        costPerAddress.put(new Address("Россия", "Москва"), 100);
        costPerAddress.put(new Address("Россия", "Санкт-Петербург"), 150);

        while (true) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Заполнение нового заказа.\n Введите страну: ");

            String country = scanner.nextLine();
            if (country.equals("end")) {
                break;
            }

            System.out.println("Введите город: ");
            String city = scanner.nextLine();

            System.out.println("Введите вес (кг): ");
            int weight = Integer.parseInt(scanner.nextLine());

            Address addr = new Address(country, city);
            if (costPerAddress.containsKey(addr)) {
                int cost = costPerAddress.get(addr) * weight;
                deliverySum += cost;
                System.out.println("Стоимость доставки: " + cost + " руб.");
                System.out.println("Общая стоимость всех доставок:" + deliverySum + " руб.");
            } else {
                System.out.println("Доставки по этому адресу нет");
            }
            System.out.println();
        }
    }
}

