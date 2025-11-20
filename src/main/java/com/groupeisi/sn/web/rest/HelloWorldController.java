package com.groupeisi.sn.web.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for testing ms2 connectivity.
 */
@RestController
@RequestMapping("/api")
public class HelloWorldController {

    private static final Logger LOG = LoggerFactory.getLogger(HelloWorldController.class);

    /**
     * GET /hello : Say hello from ms2
     *
     * @return a greeting message from ms2
     */
    @GetMapping("/hello")
    public ResponseEntity<HelloResponse> hello() {
        LOG.info("Hello endpoint called on ms2");
        HelloResponse response = new HelloResponse(
            "Hello! Je m'appelle ms2",
            "ms2",
            8082
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /status : Get ms2 status
     *
     * @return status information
     */
    @GetMapping("/status")
    public ResponseEntity<StatusResponse> status() {
        LOG.info("Status endpoint called on ms2");
        StatusResponse response = new StatusResponse(
            "ms2",
            "UP",
            "Microservice 2 is running successfully"
        );
        return ResponseEntity.ok(response);
    }

    // Inner classes for responses
    public record HelloResponse(String message, String serviceName, int port) {}
    public record StatusResponse(String serviceName, String status, String description) {}
}