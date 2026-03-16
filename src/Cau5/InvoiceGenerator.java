package Cau5;
import Cau5.model.*;

public class InvoiceGenerator {
    public void generate(Order order, double discountValue) {
        System.out.println("\nHÓA ĐƠN");
        System.out.println("Khách hàng: " + order.customer.name);
        for (OrderItem item : order.items) {
            System.out.println("- " + item.product.name + " x" + item.quantity + ": " + item.getSubTotal());
        }
        System.out.println("Tổng tiền: " + order.totalAmount);
        System.out.println("Giảm giá: " + discountValue);
        System.out.println("Cần thanh toán: " + order.finalAmount);
    }
}