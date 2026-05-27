package com.richard.usage.infrastructure.messaging;


import com.richard.usage.infrastructure.messaging.event.AlertingEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Slf4j
@Component
public class ProducerEvent {

    private final KafkaTemplate<String, AlertingEvent> kafkaTemplate;

    public void sendEvent(AlertingEvent event) {
        kafkaTemplate.send("energy-alerts", event);
        log.info("Ingested Energy Usage Event: {}", event);
    }

}
