package com.examen.kafka.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
@Service
public class KafkaProducer {
    private static final String TOPIC = "earthquake";
    private static final Logger logger = LoggerFactory.getLogger(KafkaProducer.class);
    private final KafkaTemplate<String, String> kafkaTemplate;
    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public CompletableFuture<SendResult<String, String>> send(String mensaje) {
        logger.info("Send message to topic {}", TOPIC);
        return kafkaTemplate.send(TOPIC, mensaje).whenComplete((resultado, excepcion) -> {

            if (excepcion != null) {
                logger.error("Error al enviar el evento PrincipalReceived al ", excepcion);
            } else {
                logger.info("Evento PrincipalReceived enviado correctamente: topic={}, partition={}, offset={}, key={}, evento={}",
                        resultado.getRecordMetadata().topic(),
                        resultado.getRecordMetadata().partition(),
                        resultado.getRecordMetadata().offset(),
                        resultado.getProducerRecord().key(),
                        mensaje);
            }
        });
    }

}
