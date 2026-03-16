package BTTH.Payment;

public class CreditCardPayment implements PaymentMethod {
    public boolean process(double amount) {
        System.out.println("Xử lý thanh toán qua thẻ tín dụng: " + amount + " - Thành công!");
        return true;
    }
}
