package com.examen.kafka.services;

import com.examen.kafka.clients.EarthQuakeClient;
import org.springframework.stereotype.Service;

@Service
public class EarthQuakeService {
    private final EarthQuakeClient earthQuakeClient;
    public EarthQuakeService(EarthQuakeClient earthQuakeClient) {
        this.earthQuakeClient = earthQuakeClient;
    }
    public String obtenerEarthQuakes() {
        var t = earthQuakeClient.obtenerEarthquake();
        System.out.println(t);
        return t;
    }
}
