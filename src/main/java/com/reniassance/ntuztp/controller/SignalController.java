package com.reniassance.ntuztp.controller;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/signal")
public class SignalController {

    private final ZeebeClient zeebeClient;

    public SignalController(ZeebeClient zeebeClient) {
        this.zeebeClient = zeebeClient;
    }

    @PostMapping("/ansiblesignal")
    public ResponseEntity<String> publishSignal(@RequestBody(required = false) Map<String, Object> variables) {
        zeebeClient
            .newBroadcastSignalCommand()
            .signalName("ansiblesignal")
            .variables(variables != null ? variables : Map.of())
            .send()
            .join();

        return ResponseEntity.ok("Signal 'ansiblesignal' published successfully.");
    }
}
