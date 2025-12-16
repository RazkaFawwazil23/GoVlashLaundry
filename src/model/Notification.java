package model;

public class Notification {
    private int transactionID;
    private int customerID;
    private int serviceID;
    private Integer staffID;
    private double weight;
    private String status;
    private String transactionDate;

    public Notification(int transactionID, int customerID, int serviceID,
                       Integer staffID, double weight,
                       String status, String transactionDate) {
        this.transactionID = transactionID;
        this.customerID = customerID;
        this.serviceID = serviceID;
        this.staffID = staffID;
        this.weight = weight;
        this.status = status;
        this.transactionDate = transactionDate;
    }

    public Notification(int int1, int int2, String string, boolean boolean1) {
		// TODO Auto-generated constructor stub
	}

	public int getTransactionID() { return transactionID; }
    public int getCustomerID() { return customerID; }
    public int getServiceID() { return serviceID; }
    public Integer getStaffID() { return staffID; }
    public double getWeight() { return weight; }
    public String getStatus() { return status; }
    public String getTransactionDate() { return transactionDate; }
}
