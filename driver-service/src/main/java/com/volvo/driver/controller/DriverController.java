package com.volvo.driver.controller;

import com.volvo.driver.model.Driver;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    // Mock-data: simulerar en databas med förare
    private static final Map<String, Driver> DRIVERS = new HashMap<>();

    static {
        DRIVERS.put("D001", new Driver(
                "D001", "Erik", "Johansson", "LIC-SE-001",
                "CE", "Swedish", "+46 70 123 4567",
                "erik.johansson@volvofleet.se", 12, "ON_ROUTE", "T001"
        ));
        DRIVERS.put("D002", new Driver(
                "D002", "Maria", "Lindqvist", "LIC-SE-002",
                "CE", "Swedish", "+46 70 234 5678",
                "maria.lindqvist@volvofleet.se", 8, "OFF_DUTY", "T002"
        ));
        DRIVERS.put("D003", new Driver(
                "D003", "Ahmed", "Hassan", "LIC-SE-003",
                "C", "Swedish", "+46 70 345 6789",
                "ahmed.hassan@volvofleet.se", 5, "AVAILABLE", "T003"
        ));
    }

    // Hämta alla förare
    @GetMapping
    public List<Driver> getAllDrivers() {
        return List.copyOf(DRIVERS.values());
    }

    // Hämta specifik förare via ID
    @GetMapping("/{id}")
    public Driver getDriverById(@PathVariable String id) {
        Driver driver = DRIVERS.get(id);
        if (driver == null) {
            throw new RuntimeException("Förare med ID " + id + " hittades inte");
        }
        return driver;
    }

    // Hämta förare kopplad till en lastbil
    @GetMapping("/byTruck/{truckId}")
    public Driver getDriverByTruckId(@PathVariable String truckId) {
        return DRIVERS.values().stream()
                .filter(d -> truckId.equals(d.getCurrentTruckId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Ingen förare hittades för lastbil " + truckId));
    }
}
