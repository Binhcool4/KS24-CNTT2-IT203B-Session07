package Cau5;

public interface DiscountStrategy {
    double applyDiscount(double amount);
    String getDescription();
}
