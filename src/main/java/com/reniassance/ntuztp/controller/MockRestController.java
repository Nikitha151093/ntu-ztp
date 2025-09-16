package com.reniassance.ntuztp.controller;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/ansible")
public class MockRestController {

    @PostMapping("/JobId")
    public Map<String, Object> getMockJobId(@RequestBody Map<String, Object> requestBody) {
        // You can log or inspect the incoming request if needed
        System.out.println("Received request: " + requestBody);

        // Create mock response
        Map<String, Object> response = new HashMap<>();
        response.put("job", 63570);
        response.put("ignored_fields", new HashMap<>());

        return response;
    }
}
