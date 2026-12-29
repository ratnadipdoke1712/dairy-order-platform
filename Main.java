import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<OrderItem> order = new ArrayList<>();

        order.add(new OrderItem(new Product("Milk", 64, "litre"), 2));
        order.add(new OrderItem(new Product("Paneer", 400, "kg"), 0.5));
        order.add(new OrderItem(new Product("Kaju", 1000, "kg"), 0.25));
        order.add(new OrderItem(new Product("Shrikhand", 400, "kg"), 0.25));
        order.add(new OrderItem(new Product("Ice Cream", 1000, "kg"), 0.25));

        double grandTotal = 0;

        for (OrderItem item : order) {
            System.out.println(item.product.name + " x " + item.quantity + " = Rs " + item.getTotal());
            grandTotal += item.getTotal();
        }

        System.out.println("Grand Total: Rs " + grandTotal);

        double discount = 0;

        if (grandTotal > 1000) {
            discount = grandTotal * 0.05;
        }

        double finalAmount = grandTotal - discount;

        System.out.printf("Discount: Rs %.2f%n", discount);
        System.out.printf("Final Amount: Rs %.2f%n", finalAmount);
    }
}