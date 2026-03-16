package Cau5.model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    public String id;
    public Customer customer;
    public List<OrderItem> items = new ArrayList<>();
    public double totalAmount, finalAmount;
    public Order(String id, Customer customer) {
        this.id = id; this.customer = customer;
    }
}
