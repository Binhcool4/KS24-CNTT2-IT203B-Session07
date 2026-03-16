package BTTH.Discount;

public class PercentageDiscount implements DiscountStrategy {
    public double applyDiscount(double total) {
        return (total > 1000000) ? total * 0.9 : total;
    }
}
