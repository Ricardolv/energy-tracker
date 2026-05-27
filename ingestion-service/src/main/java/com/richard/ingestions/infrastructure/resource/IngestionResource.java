package com.richard.ingestions.infrastructure.resource;

import com.richard.ingestions.domain.IngestionService;
import com.richard.ingestions.domain.dto.EnergyUsage;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/ingestion")
public class IngestionResource {

    private final IngestionService service;

    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    public void ingestData(@RequestBody EnergyUsage request) {
        service.ingestEnergyUsage(request);
    }

}
