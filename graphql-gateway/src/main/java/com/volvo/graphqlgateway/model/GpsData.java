package com.volvo.graphqlgateway.model;

public class GpsData {
    private String id;
    private String truckId;
    private double latitude;
    private double longitude;
    private double speed;
    private String direction;
    private String currentCity;
    private String currentCountry;
    private String timestamp;
    private double distanceToDestination;
    private String estimatedArrival;

    public GpsData() {}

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
    public void setDistanceToDestination(double d) { this.distanceToDestination = d; }
    public String getEstimatedArrival() { return estimatedArrival; }
    public void setEstimatedArrival(String estimatedArrival) { this.estimatedArrival = estimatedArrival; }
}
