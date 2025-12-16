package controller;

import java.util.List;
import dataaccess.NotificationDA;
import model.Notification;

public class NotificationController {

    private NotificationDA notificationDA = new NotificationDA();

    public void sendNotification(int userID, String message) {
        notificationDA.createNotification(userID, message);
    }

    public List<Notification> viewNotifications(int userID) {
        return notificationDA.getUserNotifications(userID);
    }

    public void readNotification(int id) {
        notificationDA.markAsRead(id);
    }

    public void deleteNotification(int id) {
        notificationDA.deleteNotification(id);
    }
}
