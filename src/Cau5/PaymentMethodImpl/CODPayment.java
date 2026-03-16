package Cau5.PaymentMethodImpl;

import Cau5.PaymentMethod;

public class CODPayment implements PaymentMethod {
    @Override public void processPayment(double amount) {
        System.out.println("Thanh toán COD " + amount + " thành công.");
    }
}
