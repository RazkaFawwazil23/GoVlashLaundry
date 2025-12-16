package controller;

import java.util.List;

import dataaccess.TransactionDA;
import model.Transaction;

public class TransactionController {

    private TransactionDA transactionDA = new TransactionDA();

    // Customer
    public boolean createTransaction(int customerID, int serviceID, double weight) {
        if (weight < 2 || weight > 50) return false;
        transactionDA.createTransaction(customerID, serviceID, weight);
        return true;
    }

    public List<Transaction> viewCustomerHistory(int customerID) {
        return transactionDA.getCustomerTransactions(customerID);
    }

    // Receptionist
    public List<Transaction> viewPendingTransactions() {
        return transactionDA.getPendingTransactions();
    }

    public void assignStaff(int transactionID, int staffID) {
        transactionDA.assignStaff(transactionID, staffID);
    }

    // Laundry Staff
    public List<Transaction> viewStaffTransactions(int staffID) {
        return transactionDA.getStaffTransactions(staffID);
    }

    public void finishTransaction(int transactionID) {
        transactionDA.markAsFinished(transactionID);
    }

    // Admin
    public List<Transaction> viewAllTransactions() {
        return transactionDA.getAllTransactions();
    }

    public List<Transaction> viewFinishedTransactions() {
        return transactionDA.getFinishedTransactions();
    }
}
