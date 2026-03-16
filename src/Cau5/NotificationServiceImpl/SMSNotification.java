package Cau5.NotificationServiceImpl;

import Cau5.NotificationService;
import Cau5.model.Customer;

public class SMSNotification implements NotificationService {
    @Override
    public void send(String message, Customer customer) {
        System.out.println("SMS Gửi đến số " + customer.phone + ": " + message);
    }
}