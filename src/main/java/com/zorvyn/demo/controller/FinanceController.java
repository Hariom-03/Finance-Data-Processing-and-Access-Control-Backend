package com.zorvyn.demo.controller;

import com.zorvyn.demo.model.FinanceRecord;
import com.zorvyn.demo.model.User;
import com.zorvyn.demo.service.FinanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/records")
@RequiredArgsConstructor
public class FinanceController {

    private final FinanceService financeService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public ResponseEntity<FinanceRecord> createRecord(@RequestBody FinanceRecord record, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(financeService.createRecord(record, user));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('VIEWER', 'ANALYST', 'ADMIN')")
    public ResponseEntity<List<FinanceRecord>> getAllRecords(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(financeService.getAllRecords(user));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FinanceRecord> updateRecord(@PathVariable Long id, @RequestBody FinanceRecord recordDetails, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(financeService.updateRecord(id, recordDetails, user));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id, @AuthenticationPrincipal User user) {
        financeService.deleteRecord(id, user);
        return ResponseEntity.noContent().build();
    }
}
