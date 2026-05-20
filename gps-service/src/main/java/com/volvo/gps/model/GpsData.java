package com.volvo.gps.model;

public class GpsData {

    private String id;
    private String truckId;
    private double latitude;
    private double longitude;
    private double speed;           // km/h
    private String direction;       // N, NE, E, SE, S, SW, W, NW
    private String currentCity;
    private String currentCountry;
    private String timestamp;
    private double distanceToDestination; // km
    private String estimatedArrival;

    public GpsData() {}

    public GpsData(String id, String truckId, double latitude, double longitude,
                   double speed, String direction, String currentCity,
                   String currentCountry, String timestamp,
                   double distanceToDestination, String estimatedArrival) {
        this.id = id;
        this.truckId = truckId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.speed = speed;
        this.direction = direction;
        this.currentCity = currentCity;
        this.currentCountry = currentCountry;
        this.timestamp = timestamp;
        this.distanceToDestination = distanceToDestination;
        this.estimatedArrival = estimatedArrival;
    }

    // Getters och Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTruckId() { return truckId; }
    public void setTruckId(String truckId) { this.truckId = truckId; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }

    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }

    public String getCurrentCity() { return currentCity; }
    public void setCurrentCity(String currentCity) { this.currentCity = currentCity; }

    public String getCurrentCountry() { return currentCountry; }
    public void setCurrentCountry(String currentCountry) { this.currentCountry = currentCountry; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public double getDistanceToDestination() { return distanceToDestination; }
    public void setDistanceToDestination(double distanceToDestination) {
        this.distanceToDestination = distanceToDestination;
    }

    public String getEstimatedArrival() { return estimatedArrival; }
    public void setEstimatedArrival(String estimatedArrival) { this.estimatedArrival = estimatedArrival; }
}
