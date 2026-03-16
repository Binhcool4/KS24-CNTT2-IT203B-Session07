package Cau6;

import Cau5.*; // Kế thừa các interface từ bài trước

public interface SalesChannelFactory {
    DiscountStrategy createDiscount();
    PaymentMethod createPayment();
    NotificationService createNotification();
    String getChannelName();
}