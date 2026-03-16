package BTTH.Payment;

public class CODPayment implements PaymentMethod {
    public boolean process(double amount) {
        System.out.println("Thanh toán COD: " + amount + " - Thành công!");
        return true;
    }
}