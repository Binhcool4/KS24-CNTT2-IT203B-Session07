package Cau5.PaymentMethodImpl;

import Cau5.PaymentMethod;

public class MomoPayment implements PaymentMethod {
    @Override public void processPayment(double amount) {
        System.out.println("Thanh toán " + amount + " qua MoMo thành công.");
    }
}
