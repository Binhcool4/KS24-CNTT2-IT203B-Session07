package Cau4;

public class Main {
    public static void main(String[] args) {
        OrderService service1 = new OrderService(new FileOrderRepository(), new EmailService());
        service1.createOrder("ORD001", "loi@example.com");

        OrderService service2 = new OrderService(new DatabaseOrderRepository(), new SMSNotification());
        service2.createOrder("ORD002", "0901234567");
    }
}
