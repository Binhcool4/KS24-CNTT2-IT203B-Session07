package BTTH;

import BTTH.Discount.*;
import BTTH.Model.*;
import BTTH.Notification.EmailService;
import BTTH.Payment.*;
import BTTH.Repository.FileOrderRepository;
import BTTH.Service.OrderService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nHỆ THỐNG ĐƠN HÀNG");
            System.out.println("1. Tạo đơn hàng mới");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt(); sc.nextLine();

            if (choice == 0) break;

            System.out.print("Nhập tên khách hàng: "); String name = sc.nextLine();
            System.out.print("Nhập email: "); String email = sc.nextLine();
            System.out.print("Nhập tổng tiền đơn hàng: "); double total = sc.nextDouble();

            System.out.println("Chọn loại giảm giá:\n1. Giảm 10% (>1tr)\n2. Giảm 50k\n3. Không giảm");
            int dChoice = sc.nextInt();
            DiscountStrategy ds = switch(dChoice) {
                case 1 -> new PercentageDiscount();
                case 2 -> new FixedDiscount();
                default -> new NoDiscount();
            };

            System.out.println("Chọn phương thức thanh toán:\n1. COD\n2. Thẻ tín dụng");
            int pChoice = sc.nextInt();
            PaymentMethod pm = (pChoice == 1) ? new CODPayment() : new CreditCardPayment();

            // Khởi tạo Service với Dependency Injection
            OrderService orderService = new OrderService(ds, pm, new EmailService(), new FileOrderRepository());

            Order order = new Order(new Customer(name, email), total);
            orderService.processOrder(order);
        }
    }
}