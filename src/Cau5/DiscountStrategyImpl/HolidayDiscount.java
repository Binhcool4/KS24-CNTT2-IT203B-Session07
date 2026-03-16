package Cau5.DiscountStrategyImpl;

import Cau5.DiscountStrategy;

public class HolidayDiscount implements DiscountStrategy {

    @Override public double applyDiscount(double amount) { return amount * 0.85; }
    @Override public String getDescription() { return "Giảm giá nhân dịp lễ hội"; }
}
