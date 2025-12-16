package model;

public class Service {
    private int serviceID;
    private String serviceName;
    private String serviceDesc;
    private double servicePrice;
    private int serviceDuration;

    public Service(int id, String name, String desc, double price, int duration) {
        this.serviceID = id;
        this.serviceName = name;
        this.serviceDesc = desc;
        this.servicePrice = price;
        this.serviceDuration = duration;
    }

    public int getServiceID() { return serviceID; }
    public String getServiceName() { return serviceName; }
    public String getServiceDesc() { return serviceDesc; }
    public double getServicePrice() { return servicePrice; }
    public int getServiceDuration() { return serviceDuration; }
}
