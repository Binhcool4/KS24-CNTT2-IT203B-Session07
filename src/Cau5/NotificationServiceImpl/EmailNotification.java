package Cau5.NotificationServiceImpl;

import Cau5.NotificationService;
import Cau5.model.Customer;

public class EmailNotification implements NotificationService {
    @Override
    public void send(String message, Customer customer) {
        System.out.println("Email Gửi đến " + customer.email + ": " + message);
    }
}