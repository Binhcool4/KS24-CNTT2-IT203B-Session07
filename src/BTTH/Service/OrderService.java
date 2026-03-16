package BTTH.Service;

import BTTH.Discount.DiscountStrategy;
import BTTH.Model.Order;
import BTTH.Notification.NotificationService;
import BTTH.Payment.PaymentMethod;
import BTTH.Repository.OrderRepository;

public class OrderService {
    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;
    private OrderRepository repository;

    public OrderService(DiscountStrategy ds, PaymentMethod pm,
                        NotificationService ns, OrderRepository or) {
        this.discount = ds;
        this.payment = pm;
        this.notification = ns;
        this.repository = or;
    }

    public void processOrder(Order order) {
        double finalPrice = discount.applyDiscount(order.totalAmount);

        System.out.println("\nXỬ LÝ ĐƠN HÀNG");
        System.out.println("Tổng tiền: " + order.totalAmount);
        System.out.println("Sau giảm giá: " + finalPrice);

        if (payment.process(finalPrice)) {
            repository.save(order);
            notification.send("Đơn hàng của bạn đã được xác nhận.", order.customer.email);
        }
    }
}
