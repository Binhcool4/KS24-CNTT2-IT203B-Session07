package Cau5;

import Cau5.model.*;
import Cau5.OrderRepositoryImpl.*;
import Cau5.NotificationServiceImpl.*;
import Cau5.DiscountStrategyImpl.*;
import Cau5.PaymentMethodImpl.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        OrderRepository repo = new DatabaseOrderRepository();
        NotificationService emailService = new EmailNotification();
        OrderService orderService = new OrderService(repo, emailService);

        List<Product> productList = new ArrayList<>();
        List<Customer> customerList = new ArrayList<>();

        productList.add(new Product("SP01", "Laptop", 15000000));
        customerList.add(new Customer("Nguyễn Văn A", "a@example.com", "0123456789"));

        while (true) {
            System.out.println("\n================ MENU QUẢN LÝ ĐƠN HÀNG (SOLID) ================");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Thêm khách hàng mới");
            System.out.println("3. Tạo đơn hàng mới (Mua hàng)");
            System.out.println("4. Xem danh sách đơn hàng");
            System.out.println("5. Tính tổng doanh thu");
            System.out.println("6. Thêm phương thức thanh toán mới (Mô phỏng OCP)");
            System.out.println("7. Thêm chiến lược giảm giá mới (Mô phỏng OCP)");
            System.out.println("8. Thoát");
            System.out.print(">>> Nhập lựa chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Mã SP: "); String pid = sc.nextLine();
                    System.out.print("Tên SP: "); String pname = sc.nextLine();
                    System.out.print("Giá SP: "); double pprice = sc.nextDouble();
                    productList.add(new Product(pid, pname, pprice));
                    System.out.println("Đã thêm sản phẩm " + pid);
                    break;

                case 2:
                    System.out.print("Tên khách hàng: "); String cname = sc.nextLine();
                    System.out.print("Email: "); String cemail = sc.nextLine();
                    System.out.print("Số ĐT: "); String cphone = sc.nextLine();
                    customerList.add(new Customer(cname, cemail, cphone));
                    System.out.println("Đã thêm khách hàng " + cname);
                    break;

                case 3:
                    if (productList.isEmpty() || customerList.isEmpty()) {
                        System.out.println("! Lỗi: Phải có SP và Khách hàng mới tạo được đơn.");
                        break;
                    }
                    System.out.println("Chọn khách hàng (0-" + (customerList.size()-1) + "):");
                    for(int i=0; i<customerList.size(); i++) System.out.println(i + ". " + customerList.get(i).name);
                    Customer selectedC = customerList.get(sc.nextInt());

                    System.out.println("Chọn sản phẩm (0-" + (productList.size()-1) + "):");
                    for(int i=0; i<productList.size(); i++) System.out.println(i + ". " + productList.get(i).name);
                    Product selectedP = productList.get(sc.nextInt());

                    Order newOrder = new Order("ORD" + (repo.findAll().size() + 1), selectedC);
                    newOrder.items.add(new OrderItem(selectedP, 1));

                    System.out.println("Chọn giảm giá: 1. 10% | 2. Cố định 50k | 3. Holiday (15%) | 4. Không");
                    int dType = sc.nextInt();
                    DiscountStrategy ds = switch(dType) {
                        case 1 -> new PercentageDiscount(10);
                        case 2 -> new FixedDiscount(50000);
                        case 3 -> new HolidayDiscount();
                        default -> new PercentageDiscount(0);
                    };

                    System.out.println("Chọn thanh toán: 1.Thẻ | 2.MoMo | 3.VNPay | 4.COD");
                    int pType = sc.nextInt();
                    PaymentMethod pm = switch(pType) {
                        case 1 -> new CreditCardPayment();
                        case 2 -> new MomoPayment();
                        case 3 -> new VNPayPayment();
                        default -> new CODPayment();
                    };

                    orderService.placeOrder(newOrder, ds, pm);
                    break;

                case 4:
                    System.out.println("\nDANH SÁCH ĐƠN HÀNG ĐÃ LƯU");
                    for (Order o : repo.findAll()) {
                        System.out.println("ID: " + o.id + " | Khách: " + o.customer.name + " | Tổng: " + o.finalAmount);
                    }
                    break;

                case 5:
                    double totalRevenue = repo.findAll().stream().mapToDouble(o -> o.finalAmount).sum();
                    System.out.println("\nTỔNG DOANH THU HỆ THỐNG: " + totalRevenue + " VNĐ");
                    break;

                case 6:
                    System.out.print("Nhập tên phương thức thanh toán mới (VD: ZaloPay): ");
                    String newPay = sc.nextLine();
                    System.out.println("Hệ thống Đã tích hợp thành công cổng " + newPay );
                    break;

                case 7: // Mở rộng Giảm giá mới
                    System.out.print("Nhập tên chiến lược giảm giá mới : ");
                    String newDisc = sc.nextLine();
                    System.out.println("Hệ thống Đã thêm chiến lược " + newDisc );
                    break;

                case 8: // Thoát
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống");
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}