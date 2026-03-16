package Cau5.DiscountStrategyImpl;

import Cau5.DiscountStrategy;

public class FixedDiscount implements DiscountStrategy {
    private double amount;
    public FixedDiscount(double amount) { this.amount = amount; }
    @Override public double applyDiscount(double totalAmount) { return Math.max(0, totalAmount - amount); }
    @Override public String getDescription() { return "Giảm giá " + amount; }
}
