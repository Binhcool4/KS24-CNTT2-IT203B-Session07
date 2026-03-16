package Cau4;

public class OrderService {
    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repository, NotificationService notification) {
        this.repository = repository;
        this.notification = notification;
    }

    public void createOrder(String orderId, String customerEmail) {
        repository.save(orderId);
        notification.send("Đơn hàng " + orderId + " đã được tạo", customerEmail);
    }
}
