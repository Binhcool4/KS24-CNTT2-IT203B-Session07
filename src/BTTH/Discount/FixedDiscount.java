package BTTH.Discount;

public class FixedDiscount implements DiscountStrategy {
    public double applyDiscount(double total) {
        return Math.max(0, total - 50000);
    }
}
