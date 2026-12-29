public class Product {
    String name;
    double price;
    String unit;

    Product(String name, double price, String unit) {
        this.name = name;
        this.price = price;
        this.unit = unit;
    }

    void display() {
        System.out.println(name + " - Rs " + price + " per " + unit);
    }
}