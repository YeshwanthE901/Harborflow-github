package com.harborflow_gate_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class containerclient {

    private final RestClient restClient;

    public containerclient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8092")
                .build();
    }

    public void updateContainerStatus(
            String containerNumber,
            String status) {

        restClient.put()
                .uri(
                    "/containers/status/{containerNumber}?status={status}",
                    containerNumber,
                    status
                )
                .retrieve()
                .toBodilessEntity();
    }
}