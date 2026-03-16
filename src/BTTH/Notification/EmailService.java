package BTTH.Notification;

public class EmailService implements NotificationService {
    public void send(String message, String recipient) {
        System.out.println("Gửi email đến " + recipient + ": " + message);
    }
}
