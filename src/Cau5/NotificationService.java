package Cau5;

import Cau5.model.Customer;

public interface NotificationService {
    void send(String message, Customer customer);
}
