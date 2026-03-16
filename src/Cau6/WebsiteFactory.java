package Cau6;

import Cau5.*;
import Cau5.DiscountStrategyImpl.PercentageDiscount;
import Cau5.PaymentMethodImpl.CreditCardPayment;
import Cau5.NotificationServiceImpl.EmailNotification;

public class WebsiteFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscount() { return new PercentageDiscount(10); } // Mã WEB10
    public PaymentMethod createPayment() { return new CreditCardPayment(); }
    public NotificationService createNotification() { return new EmailNotification(); }
    public String getChannelName() { return "Website"; }
}
