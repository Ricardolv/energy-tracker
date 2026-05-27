package com.richard.usage.infrastructure.resource;

import com.richard.usage.domain.UsageService;
import com.richard.usage.domain.dto.Usage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/usage")
public class UsageResource {

    private final UsageService usageService;

    @GetMapping("/{userId}")
    public ResponseEntity<Usage> getUserDeviceUsage(@PathVariable Long userId,
                                                    @RequestParam(defaultValue = "3") int days) {
        final Usage usage = usageService.getXDaysUsageForUser(userId, days);
        return ResponseEntity.ok(usage);
    }
}
