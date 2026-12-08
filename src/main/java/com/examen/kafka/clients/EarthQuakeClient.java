package com.examen.kafka.clients;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;


@Service
public class EarthQuakeClient {
    private final RestClient restClient;

    public EarthQuakeClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String obtenerEarthquake() {
        return restClient.get()
                .uri("earthquakes/feed/v1.0/summary/all_hour.geojson")
                .retrieve()
                .body(String.class);

    }
}
