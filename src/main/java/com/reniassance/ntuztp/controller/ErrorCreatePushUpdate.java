package com.reniassance.ntuztp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/rom-service/ntu")
public class ErrorCreatePushUpdate {

    @PostMapping("/tasks")
    public Map<String, Object> mockRomTask(@RequestBody Map<String, Object> requestBody) {
        System.out.println("Received ROM task request: " + requestBody);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "Failed");
        response.put("message", "NSO is not reachable (mocked)");
        response.put("received", requestBody);

        return response;
    }
}

