public class OrderItem {
    Product product;
    double quantity;

    OrderItem(Product product, double quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    double getTotal() {
        return product.price * quantity;
    }
}