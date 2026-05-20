package com.volvo.restgateway.controller;

import com.volvo.restgateway.model.FleetView;
import com.volvo.restgateway.service.GatewayService;
import org.springframework.web.bind.annotation.*;

/**
 * REST Gateway Controller
 *
 * Exponerar ett enkelt REST-gränssnitt mot klienten.
 * Internt gör den TRE separata anrop till mikrotjänsterna.
 *
 * Testa i Postman:
 * GET http://localhost:8084/fleet/T001
 * GET http://localhost:8084/fleet/T002
 * GET http://localhost:8084/fleet/T003
 */
@RestController
@RequestMapping("/fleet")
public class GatewayController {

    private final GatewayService gatewayService;

    public GatewayController(GatewayService gatewayService) {
        this.gatewayService = gatewayService;
    }

    /**
     * Hämtar kombinerad fordonsvy.
     * Gör 3 interna HTTP-anrop för att bygga svaret.
     */
    @GetMapping("/{truckId}")
    public FleetView getFleetView(@PathVariable String truckId) {
        return gatewayService.getFleetView(truckId);
    }
}
