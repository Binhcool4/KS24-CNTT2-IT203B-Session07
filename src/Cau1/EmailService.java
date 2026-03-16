package Cau1;

public class EmailService {
    public void sendConfirmationEmail(Order order) {
        System.out.println("Đã gửi email đến " + order.customer.email +
                ": Đơn hàng " + order.orderId + " đã được tạo thành công.");
    }
}
