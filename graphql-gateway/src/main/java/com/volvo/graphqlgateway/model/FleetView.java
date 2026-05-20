package com.volvo.graphqlgateway.model;

public class FleetView {
    private Truck truck;
    private Driver driver;
    private GpsData gps;

    public FleetView() {}

    public FleetView(Truck truck, Driver driver, GpsData gps) {
        this.truck = truck;
        this.driver = driver;
        this.gps = gps;
    }

    public Truck getTruck() { return truck; }
    public void setTruck(Truck truck) { this.truck = truck; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public GpsData getGps() { return gps; }
    public void setGps(GpsData gps) { this.gps = gps; }
}
