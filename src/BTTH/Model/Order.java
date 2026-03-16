package BTTH.Model;

public class Order {
    public Customer customer;
    public double totalAmount;
    public Order(Customer customer, double totalAmount) {
        this.customer = customer;
        this.totalAmount = totalAmount;
    }
}
