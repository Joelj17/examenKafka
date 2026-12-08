package com.examen.kafka.services;

import com.examen.kafka.clients.EarthQuakeClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EarthQuakeService {
    private Logger logger = LoggerFactory.getLogger(EarthQuakeService.class);
    private final EarthQuakeClient earthQuakeClient;
    private final KafkaProducer kafkaProducer;
    public EarthQuakeService(EarthQuakeClient earthQuakeClient, KafkaProducer kafkaProducer) {
        this.earthQuakeClient = earthQuakeClient;
        this.kafkaProducer = kafkaProducer;
    }
    public String obtenerEarthQuakes() {
        var earthquakes = earthQuakeClient.obtener();
        //logger.info(earthquakes);
        kafkaProducer.send(earthquakes);
        return earthquakes;
    }
}
