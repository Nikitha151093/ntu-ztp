package com.reniassance.ntuztp.controller;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/signal")
public class RetryProcessController {
	 private final ZeebeClient zeebeClient;

	    public RetryProcessController(ZeebeClient zeebeClient) {
	        this.zeebeClient = zeebeClient;
}
	    
	    @PostMapping("/UserRetry")
	    public ResponseEntity<String> publishSignal(@RequestBody(required = false) Map<String, Object> variables) {
	        zeebeClient
	            .newBroadcastSignalCommand()
	            .signalName("UserRetry")
	            .variables(variables != null ? variables : Map.of())
	            .send()
	            .join();

	        return ResponseEntity.ok("Signal 'retrysignal' published successfully.");
	    }
}