public class Main {
    public static void main(String[] args) {
        Product milk = new Product("Milk", 64, "litre");
        milk.display();

        int quantity = 2;
        double total = milk.price * quantity;
        System.out.println("Total: Rs " + total);
    }
}