package BTTH.Payment;

public interface PaymentMethod {
    boolean process(double amount);
}
