package Cau5.DiscountStrategyImpl;
import Cau5.DiscountStrategy;

public class PercentageDiscount implements DiscountStrategy {
    private double rate;
    public PercentageDiscount(double rate) { this.rate = rate; }
    @Override public double applyDiscount(double amount) { return amount * (1 - rate/100); }
    @Override public String getDescription() { return "Giảm giá " + rate + "%"; }
}