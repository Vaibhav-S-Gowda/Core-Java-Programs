import java.io.Serializable;

public class NotificationBean implements Serializable {

    public void sendNotification(String message) {
        System.out.println("Notification: " + message);
    }
}