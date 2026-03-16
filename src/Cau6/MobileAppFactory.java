package Cau6;

import Cau5.*;
import Cau5.DiscountStrategyImpl.PercentageDiscount;
import Cau5.PaymentMethodImpl.MomoPayment;
import Cau5.NotificationServiceImpl.SMSNotification; // Giả lập Push

public class MobileAppFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscount() { return new PercentageDiscount(15); }
    public PaymentMethod createPayment() { return new MomoPayment(); }
    public NotificationService createNotification() { return new SMSNotification(); }
    public String getChannelName() { return "Mobile App"; }
}
