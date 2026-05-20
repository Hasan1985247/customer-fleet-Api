package com.volvo.gps.controller;

import com.volvo.gps.model.GpsData;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/gps")
public class GpsController {

    // Mock-data: simulerar GPS-positioner för lastbilar
    private static final Map<String, GpsData> GPS_DATA = new HashMap<>();

    static {
        GPS_DATA.put("T001", new GpsData(
                "G001", "T001",
                57.7089, 11.9746,   // Göteborg koordinater
                82.5, "NE",
                "Göteborg", "Sweden",
                "2024-12-10T08:32:00",
                145.2, "2024-12-10T10:45:00"
        ));
        GPS_DATA.put("T002", new GpsData(
                "G002", "T002",
                59.3293, 18.0686,   // Stockholm koordinater
                0.0, "N",
                "Stockholm", "Sweden",
                "2024-12-10T08:32:00",
                0.0, "N/A - Charging"
        ));
        GPS_DATA.put("T003", new GpsData(
                "G003", "T003",
                55.6050, 13.0038,   // Malmö koordinater
                0.0, "S",
                "Malmö", "Sweden",
                "2024-12-10T08:32:00",
                320.5, "2024-12-10T14:30:00"
        ));
    }

    // Hämta all GPS-data
    @GetMapping
    public List<GpsData> getAllGpsData() {
        return List.copyOf(GPS_DATA.values());
    }

    // Hämta GPS-data för en specifik lastbil
    @GetMapping("/{truckId}")
    public GpsData getGpsDataByTruckId(@PathVariable String truckId) {
        GpsData data = GPS_DATA.get(truckId);
        if (data == null) {
            throw new RuntimeException("GPS-data för lastbil " + truckId + " hittades inte");
        }
        return data;
    }
}
