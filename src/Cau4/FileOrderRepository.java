package Cau4;

public class FileOrderRepository implements OrderRepository {
    public void save(String orderId) { System.out.println("Lưu đơn hàng vào file: " + orderId); }
}
