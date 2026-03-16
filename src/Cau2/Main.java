package Cau2;

public class Main {
    public static void main(String[] args) {
        double total = 1000000;

        OrderCalculator calc1 = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Áp dụng PercentageDiscount 10%: " + calc1.calculateFinalAmount(total));

        OrderCalculator calc2 = new OrderCalculator(new FixedDiscount(50000));
        System.out.println("Áp dụng FixedDiscount 50.000: " + calc2.calculateFinalAmount(total));

        OrderCalculator calc3 = new OrderCalculator(new NoDiscount());
        System.out.println("Áp dụng NoDiscount: " + calc3.calculateFinalAmount(total));

        OrderCalculator calc4 = new OrderCalculator(new HolidayDiscount());
        System.out.println("Thêm HolidayDiscount 15%: " + calc4.calculateFinalAmount(total));
    }
}
