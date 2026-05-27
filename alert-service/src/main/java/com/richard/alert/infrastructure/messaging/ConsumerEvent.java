package com.richard.alert.infrastructure.messaging;

import com.richard.alert.domain.AlertService;
import com.richard.alert.infrastructure.messaging.event.AlertingEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ConsumerEvent {

    private final  AlertService service;

    @KafkaListener(topics = "energy-alerts", groupId = "alert-service")
    public void consumerEvent(AlertingEvent alertingEvent) {
        service.energyUsageAlertEvent(alertingEvent);
    }

}
