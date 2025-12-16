package controller;

import java.util.List;
import dataaccess.ServiceDA;
import model.Service;

public class ServiceController {
    private ServiceDA serviceDA = new ServiceDA();

    public List<Service> getAllServices() {
        return serviceDA.getAllServices();
    }
}
