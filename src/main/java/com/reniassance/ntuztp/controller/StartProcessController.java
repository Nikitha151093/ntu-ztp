package com.reniassance.ntuztp.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.camunda.zeebe.client.ZeebeClient;
import io.camunda.zeebe.client.api.response.ProcessInstanceEvent;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/process")
public class StartProcessController {

    private final ZeebeClient zeebeClient;
    private final ObjectMapper objectMapper;

    public StartProcessController(ZeebeClient zeebeClient, ObjectMapper objectMapper) {
        this.zeebeClient = zeebeClient;
        this.objectMapper = objectMapper;
    }

    @PostMapping(path = "/start", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<JsonNode> startProcess(@RequestBody JsonNode anyJson) {
        // Ensure Zeebe receives a JSON object as variables
        ObjectNode variables = (anyJson != null && anyJson.isObject())
                ? (ObjectNode) anyJson
                : objectMapper.createObjectNode().set("payload", anyJson);

        ProcessInstanceEvent event = zeebeClient
                .newCreateInstanceCommand()
                .bpmnProcessId("ansiblesubprocess")
                .latestVersion()
                .variables(variables.toString())
                .send()
                .join();

        ObjectNode response = objectMapper.createObjectNode();
        response.put("message", "Process started successfully (POST)");
        response.put("processInstanceKey", event.getProcessInstanceKey());
        response.set("variablesSent", variables);

        return ResponseEntity.ok(response);
    }
}
