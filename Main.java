public class Main {
    public static void main(String[] args) {
        Product milk = new Product("Milk", 64, "litre");
        Product paneer = new Product("Paneer", 400, "kg");
        Product kaju = new Product("Kaju", 1000, "kg");

        milk.display();
        paneer.display();
        kaju.display();

        double milkQty = 2;
        double paneerQty = 0.5;
        double kajuQty = 0.25;

        double milkTotal = milk.price * milkQty;
        double paneerTotal = paneer.price * paneerQty;
        double kajuTotal = kaju.price * kajuQty;
        double grandTotal = milkTotal + paneerTotal + kajuTotal;

        System.out.println("Milk Total: Rs " + milkTotal);
        System.out.println("Paneer Total: Rs " + paneerTotal);
        System.out.println("Kaju Total: Rs " + kajuTotal);
        System.out.println("Grand Total: Rs " + grandTotal);
    }
}