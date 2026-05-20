package com.volvo.restgateway.model;

// Detta är den kombinerade vyn som REST-gatewayen sätter ihop
// från tre separata mikrotjänster
public class FleetView {

    private TruckData truck;
    private DriverData driver;
    private GpsData gps;

    public FleetView() {}

    public FleetView(TruckData truck, DriverData driver, GpsData gps) {
        this.truck = truck;
        this.driver = driver;
        this.gps = gps;
    }

    public TruckData getTruck() { return truck; }
    public void setTruck(TruckData truck) { this.truck = truck; }

    public DriverData getDriver() { return driver; }
    public void setDriver(DriverData driver) { this.driver = driver; }

    public GpsData getGps() { return gps; }
    public void setGps(GpsData gps) { this.gps = gps; }

    // ---- Inre klasser som speglar svaren från mikrotjänsterna ----

    public static class TruckData {
        private String id;
        private String registrationNumber;
        private String brand;
        private String model;
        private int batteryLevel;
        private String status;
        private int mileage;
        private String lastService;
        private String ownerId;
        private String driverId;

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

    public static class DriverData {
        private String id;
        private String firstName;
        private String lastName;
        private String licenseNumber;
        private String licenseType;
        private String nationality;
        private String phoneNumber;
        private String email;
        private int yearsExperience;
        private String status;
        private String currentTruckId;

        // Getters och Setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        public String getLicenseNumber() { return licenseNumber; }
        public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
        public String getLicenseType() { return licenseType; }
        public void setLicenseType(String licenseType) { this.licenseType = licenseType; }
        public String getNationality() { return nationality; }
        public void setNationality(String nationality) { this.nationality = nationality; }
        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public int getYearsExperience() { return yearsExperience; }
        public void setYearsExperience(int yearsExperience) { this.yearsExperience = yearsExperience; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getCurrentTruckId() { return currentTruckId; }
        public void setCurrentTruckId(String currentTruckId) { this.currentTruckId = currentTruckId; }
    }

    public static class GpsData {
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
}
