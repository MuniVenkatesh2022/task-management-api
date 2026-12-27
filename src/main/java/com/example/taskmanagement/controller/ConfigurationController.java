package com.example.taskmanagement.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/config")
public class ConfigurationController {

    @Value("${app.environment}")
    private String environment;

    @Value("${app.message}")
    private String message;

    @Value("${app.max-tasks}")
    private int maxTasks;

    @GetMapping
    public Map<String, Object> getConfiguration() {

        return Map.of(
                "environment", environment,
                "message", message,
                "maxTasks", maxTasks
        );
    }
}
