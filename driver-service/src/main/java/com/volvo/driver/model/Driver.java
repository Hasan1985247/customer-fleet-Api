package com.volvo.driver.model;

public class Driver {

    private String id;
    private String firstName;
    private String lastName;
    private String licenseNumber;
    private String licenseType;     // CE, C, B
    private String nationality;
    private String phoneNumber;
    private String email;
    private int yearsExperience;
    private String status;          // AVAILABLE, ON_ROUTE, OFF_DUTY
    private String currentTruckId;

    public Driver() {}

    public Driver(String id, String firstName, String lastName, String licenseNumber,
                  String licenseType, String nationality, String phoneNumber,
                  String email, int yearsExperience, String status, String currentTruckId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.licenseNumber = licenseNumber;
        this.licenseType = licenseType;
        this.nationality = nationality;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.yearsExperience = yearsExperience;
        this.status = status;
        this.currentTruckId = currentTruckId;
    }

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
