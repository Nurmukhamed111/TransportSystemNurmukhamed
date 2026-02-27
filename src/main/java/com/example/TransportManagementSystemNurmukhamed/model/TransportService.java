package com.example.TransportManagementSystemNurmukhamed.model;

public class TransportService {

    private Long id;
    private String serviceName;
    private String routeFrom;
    private String routeTo;
    private String departureTime;
    private String arrivalTime;
    private double price;

    public TransportService() {}

    public TransportService(Long id, String serviceName, String routeFrom, String routeTo,
                            String departureTime, String arrivalTime, double price) {
        this.id = id;
        this.serviceName = serviceName;
        this.routeFrom = routeFrom;
        this.routeTo = routeTo;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public String getRouteFrom() { return routeFrom; }
    public void setRouteFrom(String routeFrom) { this.routeFrom = routeFrom; }

    public String getRouteTo() { return routeTo; }
    public void setRouteTo(String routeTo) { this.routeTo = routeTo; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "TransportService{id=" + id + ", serviceName='" + serviceName + "', routeFrom='" + routeFrom +
               "', routeTo='" + routeTo + "', departureTime='" + departureTime +
               "', arrivalTime='" + arrivalTime + "', price=" + price + "}";
    }
}
