package com.richard.ingestions.domain.mapper;

import com.richard.ingestions.domain.dto.EnergyUsage;
import com.richard.ingestions.infrastructure.messaging.event.EnergyUsageEvent;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface EnergyUsageMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    EnergyUsageEvent toEnergyUsageEvent(EnergyUsage energyUsage);

}
