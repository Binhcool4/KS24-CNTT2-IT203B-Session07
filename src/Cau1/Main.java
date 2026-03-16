package Cau1;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("SP01", "Laptop", 15000000);
        Product p2 = new Product("SP02", "Chuột", 300000);
        Customer customer = new Customer("Nguyễn Văn A", "a@example.com");

        Order order = new Order("ORD001", customer);
        order.addProduct(p1);
        order.addProduct(p2);
        System.out.println("Đơn hàng " + order.orderId + " được tạo.");

        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        System.out.println("Tính tổng tiền: " + total);

        OrderRepository repository = new OrderRepository();
        repository.save(order);

        EmailService emailService = new EmailService();
        emailService.sendConfirmationEmail(order);
    }
}
