package Cau6;

import Cau5.model.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MultichannelOrderService multiService = new MultichannelOrderService();
        SalesChannelFactory currentFactory = new WebsiteFactory();

        Customer guest = new Customer("Lợi Bùi", "loi@pro.com", "0987");
        Product laptop = new Product("SP01", "Laptop Gaming", 20000000);

        while (true) {
            System.out.println("\nHỆ THỐNG BÁN HÀNG ĐA KÊNH");
            System.out.println("Kênh hiện tại: " + currentFactory.getChannelName());
            System.out.println("1. Chọn kênh (Website / Mobile / POS)");
            System.out.println("2. Tạo đơn hàng nhanh");
            System.out.println("3. Thêm Kênh mới");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("1. Website | 2. Mobile App");
                    int sub = sc.nextInt();
                    currentFactory = (sub == 1) ? new WebsiteFactory() : new MobileAppFactory();
                    System.out.println("=> Đã chuyển sang kênh " + currentFactory.getChannelName());
                    break;

                case 2:
                    Order order = new Order("ORD-MULTY", guest);
                    order.items.add(new OrderItem(laptop, 1));
                    multiService.processOrderWithChannel(order, currentFactory);
                    break;

                case 3:
                    System.out.println("Mô phỏng: Chỉ cần tạo thêm 'KioskFactory' implement 'SalesChannelFactory'");
                    System.out.println("Hệ thống sẽ tự nhận diện mà không cần sửa code cũ!");
                    break;

                case 0: return;
            }
        }
    }
}
