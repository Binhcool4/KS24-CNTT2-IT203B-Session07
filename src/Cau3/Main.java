package Cau3;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        PaymentMethod momo = new MomoPayment();
        processor.execute(momo, 750000);

        PaymentMethod card = new CreditCardPayment();
        processor.execute(card, 1000000);

        PaymentMethod cod = new CODPayment();
        processor.execute(cod, 500000);

        System.out.println("\nKIỂM TRA NGUYÊN LÝ LSP");
        PaymentMethod myPayment;

        myPayment = new CreditCardPayment();
        System.out.print("[LSP Check] Đang dùng Thẻ: ");
        processor.execute(myPayment, 1000000);

        myPayment = new MomoPayment();
        System.out.print("[LSP Check] Thay bằng MoMo: ");
        processor.execute(myPayment, 1000000);

        System.out.println("\nChương trình vẫn chạy đúng");
    }
}