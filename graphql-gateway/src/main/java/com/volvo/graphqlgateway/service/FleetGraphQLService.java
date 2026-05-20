package com.volvo.graphqlgateway.service;

import com.volvo.graphqlgateway.model.Driver;
import com.volvo.graphqlgateway.model.FleetView;
import com.volvo.graphqlgateway.model.GpsData;
import com.volvo.graphqlgateway.model.Truck;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * GraphQL Gateway Service
 *
 * Hämtar data från samma tre mikrotjänster som REST-gatewayen,
 * men här är det KLIENTEN som bestämmer vilka fält den vill ha
 * via GraphQL-schemat. Servern returnerar bara det som efterfrågas.
 *
 * LÖSNINGEN på over-fetching och under-fetching:
 * - ETT enda GraphQL-anrop ersätter TRE REST-anrop
 * - Klienten får bara de fält den faktiskt bett om
 */
@Service
public class FleetGraphQLService {

    private final RestTemplate restTemplate;

    private static final String TRUCK_SERVICE_URL  = "http://localhost:8081/trucks/";
    private static final String DRIVER_SERVICE_URL = "http://localhost:8082/drivers/byTruck/";
    private static final String GPS_SERVICE_URL    = "http://localhost:8083/gps/";

    public FleetGraphQLService() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * Hämtar kombinerad fordonsvy.
     * GraphQL-resolvern anropar denna metod och returnerar
     * bara de fält som klienten begärt i sin query.
     */
    public FleetView getFleetView(String truckId) {
        Truck truck = restTemplate.getForObject(TRUCK_SERVICE_URL + truckId, Truck.class);
        Driver driver = restTemplate.getForObject(DRIVER_SERVICE_URL + truckId, Driver.class);
        GpsData gps = restTemplate.getForObject(GPS_SERVICE_URL + truckId, GpsData.class);
        return new FleetView(truck, driver, gps);
    }

    public Truck getTruck(String id) {
        return restTemplate.getForObject(TRUCK_SERVICE_URL + id, Truck.class);
    }

    public Driver getDriver(String id) {
        return restTemplate.getForObject(DRIVER_SERVICE_URL + id, Driver.class);
    }

    public GpsData getGpsData(String truckId) {
        return restTemplate.getForObject(GPS_SERVICE_URL + truckId, GpsData.class);
    }
}
