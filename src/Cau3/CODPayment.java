package Cau3;

public class CODPayment implements CODPayable{
    @Override
    public void process(double amount) {
        processCOD(amount);
    }

    @Override
    public void processCOD(double amount) {
        System.out.println("Xử lý thanh toán COD: " + amount + " - Thành công.");
    }
}
