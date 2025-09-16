package com.reniassance.ntuztp.config;

import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ZeebeClientConfig {

    @Bean(destroyMethod = "close")
    public ZeebeClient zeebeClient(@Value("${zeebe.client.broker.gateway-address:localhost:26500}") String gatewayAddress) {
        System.out.println("[Zeebe] Connecting to " + gatewayAddress);
        return ZeebeClient.newClientBuilder()
                .gatewayAddress(gatewayAddress)
                .usePlaintext() // This is critical to avoid TLS
                .build();
    }
}
