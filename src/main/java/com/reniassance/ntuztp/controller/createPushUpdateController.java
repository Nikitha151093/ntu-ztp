package com.reniassance.ntuztp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/rom")
public class createPushUpdateController {

    @PostMapping("/tasks")
    public Map<String, Object> mockRomTask(@RequestBody Map<String, Object> requestBody) {
        System.out.println("Received ROM task request: " + requestBody);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "Created");
        response.put("message", "ROM task triggered successfully");
        response.put("received", requestBody);

        return response;
    }
}

