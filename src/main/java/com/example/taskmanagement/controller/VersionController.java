package com.example.taskmanagement.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class VersionController {

    @GetMapping("/version")
    public Map<String, String> getVersion() {
        return Map.of(
                "application", "Task Management API",
                "version", "2.0.0",
                "message", "Learning Azure deployment rollback"
        );
    }
}
