package com.zorvyn.demo.controller;

import com.zorvyn.demo.dto.SummaryResponse;
import com.zorvyn.demo.model.User;
import com.zorvyn.demo.service.FinanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final FinanceService financeService;

    @GetMapping("/summary")
    @PreAuthorize("hasAnyRole('VIEWER', 'ANALYST', 'ADMIN')")
    public ResponseEntity<SummaryResponse> getSummary(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(financeService.getSummary(user));
    }
}
