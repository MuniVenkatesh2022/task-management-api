package com.example.taskmanagement.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/logs")
public class LoggingController {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingController.class);

    @GetMapping("/success")
    public String success() {

        log.info("Success API request received");
        log.debug("Processing success API request");

        return "Request processed successfully";
    }

    @GetMapping("/warning")
    public String warning() {

        log.warn("Simulated application warning");

        return "Warning generated successfully";
    }

    @GetMapping("/error")
    public String error() {

        log.info("Error API request received");

        try {
            throw new IllegalStateException(
                    "Simulated production exception"
            );
        } catch (Exception e) {

            log.error("Failed to process API request", e);

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Internal server error",
                    e
            );
        }
    }
}
