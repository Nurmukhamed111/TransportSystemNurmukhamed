package com.example.TransportManagementSystemNurmukhamed.model;

public class Bus {

    private Long id;
    private String routeNumber;
    private String brand;
    private int capacity;
    private String status; // ACTIVE, INACTIVE, MAINTENANCE

    public Bus() {}

    public Bus(Long id, String routeNumber, String brand, int capacity, String status) {
        this.id = id;
        this.routeNumber = routeNumber;
        this.brand = brand;
        this.capacity = capacity;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRouteNumber() { return routeNumber; }
    public void setRouteNumber(String routeNumber) { this.routeNumber = routeNumber; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Bus{id=" + id + ", routeNumber='" + routeNumber + "', brand='" + brand +
               "', capacity=" + capacity + ", status='" + status + "'}";
    }
}
