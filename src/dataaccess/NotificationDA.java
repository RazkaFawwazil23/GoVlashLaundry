package dataaccess;

import java.sql.*;
import java.util.*;
import database.Connect;
import model.Notification;

public class NotificationDA {

    private Connect db = Connect.getInstance();

    public void createNotification(int userID, String message) {
        String query =
            "INSERT INTO notification VALUES (NULL, ?, ?, false)";
        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setInt(1, userID);
            ps.setString(2, message);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Notification> getUserNotifications(int userID) {
        List<Notification> list = new ArrayList<>();
        String query = "SELECT * FROM notification WHERE userID = ?";

        PreparedStatement ps = db.prepareStatement(query);
        try {
            ps.setInt(1, userID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Notification(
                    rs.getInt("notificationID"),
                    rs.getInt("userID"),
                    rs.getString("message"),
                    rs.getBoolean("isRead")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void markAsRead(int notificationID) {
        db.execUpdate(
            "UPDATE notification SET isRead = true WHERE notificationID = "
            + notificationID
        );
    }

    public void deleteNotification(int notificationID) {
        db.execUpdate(
            "DELETE FROM notification WHERE notificationID = "
            + notificationID
        );
    }
}
