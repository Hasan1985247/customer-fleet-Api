package com.volvo.truck.controller;

import com.volvo.truck.model.Truck;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/trucks")
public class TruckController {

    // Mock-data: simulerar en databas med lastbilar
    private static final Map<String, Truck> TRUCKS = new HashMap<>();

    static {
        TRUCKS.put("T001", new Truck(
                "T001", "ABC 123", "Volvo", "FH Electric",
                78, "ACTIVE", 45230, "2024-11-15", "O001", "D001"
        ));
        TRUCKS.put("T002", new Truck(
                "T002", "DEF 456", "Volvo", "FM Electric",
                23, "CHARGING", 82100, "2024-10-22", "O002", "D002"
        ));
        TRUCKS.put("T003", new Truck(
                "T003", "GHI 789", "Volvo", "FH Diesel",
                100, "IDLE", 120500, "2024-12-01", "O001", "D003"
        ));
    }

    // Hämta alla lastbilar
    @GetMapping
    public List<Truck> getAllTrucks() {
        return List.copyOf(TRUCKS.values());
    }

    // Hämta specifik lastbil via ID
    @GetMapping("/{id}")
    public Truck getTruckById(@PathVariable String id) {
        Truck truck = TRUCKS.get(id);
        if (truck == null) {
            throw new RuntimeException("Lastbil med ID " + id + " hittades inte");
        }
        return truck;
    }
}
