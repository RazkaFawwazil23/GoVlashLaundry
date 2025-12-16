package dataaccess;

import java.sql.*;
import java.util.*;
import database.Connect;
import model.Service;

public class ServiceDA {

    private Connect db = Connect.getInstance();

    public List<Service> getAllServices() {
        List<Service> list = new ArrayList<>();
        ResultSet rs = db.execQuery("SELECT * FROM service");

        try {
            while (rs.next()) {
                list.add(new Service(
                    rs.getInt("serviceID"),
                    rs.getString("serviceName"),
                    rs.getString("serviceDesc"),
                    rs.getDouble("servicePrice"),
                    rs.getInt("serviceDuration")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
