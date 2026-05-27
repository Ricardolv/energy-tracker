package com.richard.insight.infrastructure.resource;

import com.richard.insight.domain.InsightService;
import com.richard.insight.domain.dto.Insight;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/insight")
public class InsightResource {

    private final InsightService insightService;

    @GetMapping("/saving-tips/{userId}")
    public ResponseEntity<Insight> getSavingTips(@PathVariable Long userId) {
        final Insight insight = insightService.getSavingsTips(userId);
        return ResponseEntity.ok(insight);
    }

    @GetMapping("/overview/{userId}")
    public ResponseEntity<Insight> getOverview(@PathVariable Long userId) {
        final Insight insight = insightService.getOverview(userId);
        return ResponseEntity.ok(insight);
    }

}
