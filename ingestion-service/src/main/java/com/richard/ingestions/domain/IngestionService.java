package com.richard.ingestions.domain;

import com.richard.ingestions.domain.dto.EnergyUsage;
import com.richard.ingestions.domain.mapper.EnergyUsageMapper;
import com.richard.ingestions.infrastructure.messaging.ProducerEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class IngestionService {

    private final ProducerEvent producerEvent;
    private final EnergyUsageMapper mapper;

    public void ingestEnergyUsage(EnergyUsage energyUsage) {
        producerEvent.sendEvent(mapper.toEnergyUsageEvent(energyUsage));
    }
}
