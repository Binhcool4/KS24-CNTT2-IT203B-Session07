package Cau5;
import Cau5.model.*;

public class OrderService {
    private OrderRepository repo;
    private NotificationService notification;

    public OrderService(OrderRepository repo, NotificationService notification) {
        this.repo = repo;
        this.notification = notification;
    }

    public void placeOrder(Order order, DiscountStrategy discount, PaymentMethod payment) {
        double total = 0;
        for (OrderItem item : order.items) total += item.getSubTotal();
        order.totalAmount = total;
        order.finalAmount = discount.applyDiscount(total);

        new InvoiceGenerator().generate(order, total - order.finalAmount);
        payment.processPayment(order.finalAmount);
        repo.save(order);
        notification.send("Đơn hàng " + order.id + " đã tạo thành công!", order.customer);
    }
}