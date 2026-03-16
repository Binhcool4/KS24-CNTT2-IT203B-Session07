package Cau5.model;

public class OrderItem {
    public Product product;
    public int quantity;
    public OrderItem(Product product, int quantity) {
        this.product = product; this.quantity = quantity;
    }
    public double getSubTotal() { return product.price * quantity; }
}
