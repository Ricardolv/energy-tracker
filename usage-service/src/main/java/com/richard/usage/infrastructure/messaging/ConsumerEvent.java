package com.richard.usage.infrastructure.messaging;

import com.richard.usage.domain.UsageService;
import com.richard.usage.infrastructure.messaging.event.EnergyUsageEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Slf4j
@Component
public class ConsumerEvent {

    private final UsageService service;

    @KafkaListener(topics = "energy-usage", groupId = "usage-service")
    public void energyUsageEvent(EnergyUsageEvent energyUsageEvent) {
        service.energyUsageEvent(energyUsageEvent);
    }

}
