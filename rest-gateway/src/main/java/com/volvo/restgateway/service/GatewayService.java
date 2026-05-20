package com.volvo.restgateway.service;

import com.volvo.restgateway.model.FleetView;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * GatewayService demonstrerar PROBLEMET med REST i mikrotjänstmiljö:
 *
 * För att visa en enda skärmvy måste vi göra TRE separata HTTP-anrop:
 * 1. Anrop till truck-service  (port 8081)
 * 2. Anrop till driver-service (port 8082)
 * 3. Anrop till gps-service    (port 8083)
 *
 * Detta är vad som kallas "under-fetching" eller "N+1 problemet".
 * Varje anrop tar tid (latency) och returnerar ALL data från tjänsten
 * oavsett vad klienten faktiskt behöver (over-fetching).
 */
@Service
public class GatewayService {

    private final RestTemplate restTemplate;

    // URL:er till mikrotjänsterna
    private static final String TRUCK_SERVICE_URL  = "http://localhost:8081/trucks/";
    private static final String DRIVER_SERVICE_URL = "http://localhost:8082/drivers/byTruck/";
    private static final String GPS_SERVICE_URL    = "http://localhost:8083/gps/";

    public GatewayService() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Hämtar kombinerad fordonsvy för ett truck-ID.
     * Gör 3 separata HTTP-anrop - ett till varje mikrotjänst.
     *
     * @param truckId ID för den lastbil vi vill se
     * @return FleetView med data från alla tre tjänster
     */
    public FleetView getFleetView(String truckId) {

        // ANROP 1: Hämta lastbilsdata från truck-service
        // Returnerar HELA Truck-objektet även om vi kanske bara behöver registreringsnummer
        FleetView.TruckData truck = restTemplate.getForObject(
                TRUCK_SERVICE_URL + truckId,
                FleetView.TruckData.class
        );

        // ANROP 2: Hämta förardata från driver-service
        // Returnerar HELA Driver-objektet med all information
        FleetView.DriverData driver = restTemplate.getForObject(
                DRIVER_SERVICE_URL + truckId,
                FleetView.DriverData.class
        );

        // ANROP 3: Hämta GPS-data från gps-service
        // Returnerar HELA GpsData-objektet med alla koordinater och metadata
        FleetView.GpsData gps = restTemplate.getForObject(
                GPS_SERVICE_URL + truckId,
                FleetView.GpsData.class
        );

        // Sätt ihop svaret och returnera till klienten
        return new FleetView(truck, driver, gps);
    }
}
