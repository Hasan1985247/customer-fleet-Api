package com.volvo.truck.model;

public class Truck {

    private String id;
    private String registrationNumber;
    private String brand;
    private String model;
    private int batteryLevel;       // Procent 0-100
    private String status;          // ACTIVE, IDLE, CHARGING
    private int mileage;            // Total körsträcka i km
    private String lastService;     // Datum för senaste service
    private String ownerId;
    private String driverId;

    public Truck() {}

    public Truck(String id, String registrationNumber, String brand,
                 String model, int batteryLevel, String status,
                 int mileage, String lastService, String ownerId, String driverId) {
        this.id = id;
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.batteryLevel = batteryLevel;
        this.status = status;
        this.mileage = mileage;
        this.lastService = lastService;
        this.ownerId = ownerId;
        this.driverId = driverId;
    }

    // Getters och Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public int getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(int batteryLevel) { this.batteryLevel = batteryLevel; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }

    public String getLastService() { return lastService; }
    public void setLastService(String lastService) { this.lastService = lastService; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }
}
