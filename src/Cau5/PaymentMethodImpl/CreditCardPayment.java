package Cau5.PaymentMethodImpl;
import Cau5.PaymentMethod;

public class CreditCardPayment implements PaymentMethod {
    @Override public void processPayment(double amount) {
        System.out.println("Thanh toán " + amount + " qua Thẻ tín dụng thành công.");
    }
}