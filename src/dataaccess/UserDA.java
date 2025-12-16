package dataaccess;

import java.sql.*;
import database.Connect;
import model.User;

public class UserDA {

    private Connect db = Connect.getInstance();

    public User login(String email, String password) {
        String query =
            "SELECT * FROM user WHERE userEmail = ? AND userPassword = ?";
        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                    rs.getInt("userID"),
                    rs.getString("userName"),
                    rs.getString("userEmail"),
                    rs.getString("userRole"),
                    rs.getString("userDOB")
                );
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
