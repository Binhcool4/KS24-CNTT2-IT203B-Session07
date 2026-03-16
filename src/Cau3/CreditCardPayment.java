package Cau3;

public class CreditCardPayment implements CardPayable{
    @Override
    public void process(double amount) {
        processCreditCard(amount);
    }

    @Override
    public void processCreditCard(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + amount + " - Thành công.");
    }
}
