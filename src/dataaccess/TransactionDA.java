package dataaccess;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import database.Connect;
import model.Transaction;

public class TransactionDA {

    private Connect db = Connect.getInstance();

    // ================= CUSTOMER =================

    // Create transaction
    public void createTransaction(int customerID, int serviceID, double weight) {

        String query =
            "INSERT INTO transaction " +
            "(customerID, serviceID, staffID, weight, status, transactionDate) " +
            "VALUES (?, ?, NULL, ?, 'Pending', NOW())";

        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setInt(1, customerID);
            ps.setInt(2, serviceID);
            ps.setDouble(3, weight);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View transaction history (descending)
    public List<Transaction> getCustomerTransactions(int customerID) {

        List<Transaction> list = new ArrayList<>();
        String query =
            "SELECT * FROM transaction WHERE customerID = ? " +
            "ORDER BY transactionDate DESC";

        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setInt(1, customerID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= RECEPTIONIST =================

    // View pending transactions
    public List<Transaction> getPendingTransactions() {

        List<Transaction> list = new ArrayList<>();
        String query = "SELECT * FROM transaction WHERE status = 'Pending'";

        ResultSet rs = db.execQuery(query);
        try {
            while (rs.next()) {
                list.add(mapTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Assign to laundry staff
    public void assignStaff(int transactionID, int staffID) {

        String query =
            "UPDATE transaction SET staffID = ? WHERE transactionID = ?";

        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setInt(1, staffID);
            ps.setInt(2, transactionID);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= LAUNDRY STAFF =================

    // View assigned transactions
    public List<Transaction> getStaffTransactions(int staffID) {

        List<Transaction> list = new ArrayList<>();
        String query =
            "SELECT * FROM transaction WHERE staffID = ? AND status = 'Pending'";

        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setInt(1, staffID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Mark as finished
    public void markAsFinished(int transactionID) {

        String query =
            "UPDATE transaction SET status = 'Finished' WHERE transactionID = ?";

        PreparedStatement ps = db.prepareStatement(query);

        try {
            ps.setInt(1, transactionID);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= ADMIN =================

    // View all transactions
    public List<Transaction> getAllTransactions() {

        List<Transaction> list = new ArrayList<>();
        ResultSet rs = db.execQuery("SELECT * FROM transaction");

        try {
            while (rs.next()) {
                list.add(mapTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // View finished transactions
    public List<Transaction> getFinishedTransactions() {

        List<Transaction> list = new ArrayList<>();
        ResultSet rs =
            db.execQuery("SELECT * FROM transaction WHERE status = 'Finished'");

        try {
            while (rs.next()) {
                list.add(mapTransaction(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= HELPER =================

    private Transaction mapTransaction(ResultSet rs) throws SQLException {
        return new Transaction(
            rs.getInt("transactionID"),
            rs.getInt("customerID"),
            rs.getInt("serviceID"),
            rs.getObject("staffID") == null ? null : rs.getInt("staffID"),
            rs.getDouble("weight"),
            rs.getString("status"),
            rs.getString("transactionDate")
        );
    }
}
