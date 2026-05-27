package com.richard.ingestions.infrastructure.messaging;

import com.richard.ingestions.infrastructure.messaging.event.EnergyUsageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Slf4j
@Component
public class ProducerEvent {

    private final KafkaTemplate<String, EnergyUsageEvent> kafkaTemplate;

    public void sendEvent(EnergyUsageEvent event) {
        kafkaTemplate.send("energy-usage", event);
        log.info("Ingested Energy Usage Event: {}", event);
    }

}
