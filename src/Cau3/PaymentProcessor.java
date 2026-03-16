package Cau3;

public class PaymentProcessor{
    public void execute(PaymentMethod paymentMethod, double amount) {
        paymentMethod.process(amount);
    }
}
