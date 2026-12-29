import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static double readNumber(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Krupaya number taka");
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Milk", 64, "litre"));
        products.add(new Product("Paneer", 400, "kg"));
        products.add(new Product("Kaju", 1000, "kg"));
        products.add(new Product("Shrikhand", 400, "kg"));
        products.add(new Product("Ice Cream", 1000, "kg"));

        ArrayList<OrderItem> order = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        HashMap<String, Double> stock = new HashMap<>();
        stock.put("Milk", 20.0);
        stock.put("Paneer", 5.0);
        stock.put("Kaju", 2.0);
        stock.put("Shrikhand", 10.0);
        stock.put("Ice Cream", 8.0);

        while (true) {
            System.out.println("\n--- Menu ---");
            for (int i = 0; i < products.size(); i++) {
                System.out.print((i + 1) + ". ");
                products.get(i).display();
            }
            System.out.println("0. Bill");

            double choice = readNumber(sc, "Product number: ");

            if (choice == 0) {
                break;
            }
            if (choice < 1 || choice > products.size() || choice % 1 != 0) {
                System.out.println("Chukicha number");
                continue;
            }

            Product selected = products.get((int) choice - 1);
            double available = stock.get(selected.name);
            System.out.println("Stock: " + available + " " + selected.unit);

            double quantity = readNumber(sc, "Quantity: ");
            if (!(quantity > 0)) {
                System.out.println("Quantity 0 peksha jast pahije");
                continue;
            }
            if (quantity > available) {
                System.out.println("Evdha stock nahi");
                continue;
            }

            order.add(new OrderItem(selected, quantity));
            stock.put(selected.name, available - quantity);
        }

        double grandTotal = 0;
        for (OrderItem item : order) {
            System.out.println(item.product.name + " x " + item.quantity + " = Rs " + item.getTotal());
            grandTotal += item.getTotal();
        }

        double discount = 0;
        if (grandTotal > 1000) {
            discount = grandTotal * 0.05;
        }

        System.out.printf("Grand Total: Rs %.2f%n", grandTotal);
        System.out.printf("Discount: Rs %.2f%n", discount);
        System.out.printf("Final Amount: Rs %.2f%n", grandTotal - discount);
    }
}