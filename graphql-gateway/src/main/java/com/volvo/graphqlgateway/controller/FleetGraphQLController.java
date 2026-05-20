package com.volvo.graphqlgateway.controller;

import com.volvo.graphqlgateway.model.Driver;
import com.volvo.graphqlgateway.model.FleetView;
import com.volvo.graphqlgateway.model.GpsData;
import com.volvo.graphqlgateway.model.Truck;
import com.volvo.graphqlgateway.service.FleetGraphQLService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

/**
 * GraphQL Controller med Resolvers
 *
 * @QueryMapping kopplar ihop Java-metoder med GraphQL-schemat.
 * Varje metod motsvarar en "Query" i schema.graphqls.
 *
 * Testa i GraphiQL (http://localhost:8085/graphiql):
 *
 * Exempel 1 - Hämta bara registreringsnummer och batterinivå (minimalt payload):
 * query {
 *   fleetView(truckId: "T001") {
 *     truck {
 *       registrationNumber
 *       batteryLevel
 *     }
 *   }
 * }
 *
 * Exempel 2 - Hämta förare och GPS i ett enda anrop:
 * query {
 *   fleetView(truckId: "T001") {
 *     truck { registrationNumber batteryLevel status }
 *     driver { firstName lastName phoneNumber }
 *     gps { currentCity speed distanceToDestination }
 *   }
 * }
 *
 * Exempel 3 - All data (samma som REST men i ett anrop):
 * query {
 *   fleetView(truckId: "T001") {
 *     truck { id registrationNumber brand model batteryLevel status mileage }
 *     driver { id firstName lastName licenseType status }
 *     gps { latitude longitude speed currentCity estimatedArrival }
 *   }
 * }
 */
@Controller
public class FleetGraphQLController {

    private final FleetGraphQLService fleetService;

    public FleetGraphQLController(FleetGraphQLService fleetService) {
        this.fleetService = fleetService;
    }

    // Resolver för kombinerad fordonsvy
    @QueryMapping
    public FleetView fleetView(@Argument String truckId) {
        return fleetService.getFleetView(truckId);
    }

    // Resolver för enbart lastbilsdata
    @QueryMapping
    public Truck truck(@Argument String id) {
        return fleetService.getTruck(id);
    }

    // Resolver för enbart förardata
    @QueryMapping
    public Driver driver(@Argument String id) {
        return fleetService.getDriver(id);
    }

    // Resolver för enbart GPS-data
    @QueryMapping
    public GpsData gpsData(@Argument String truckId) {
        return fleetService.getGpsData(truckId);
    }
}
