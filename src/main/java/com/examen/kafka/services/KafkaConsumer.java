package com.examen.kafka.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {
    private static Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);
    @KafkaListener(
            topics = "earthquake",
            containerFactory = "statusKafkaListenerContainerFactory"
    )
    public void consumir(String mensaje) {
        logger.info("Obteniendo datos");
        logger.info(mensaje);

    }

}
