package com.zorvyn.demo.service;

import com.zorvyn.demo.dto.SummaryResponse;
import com.zorvyn.demo.model.FinanceRecord;
import com.zorvyn.demo.model.TransactionType;
import com.zorvyn.demo.model.User;
import com.zorvyn.demo.repository.FinanceRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FinanceService {

    private final FinanceRecordRepository recordRepository;

    public FinanceRecord createRecord(FinanceRecord record, User user) {
        record.setUser(user);
        return recordRepository.save(record);
    }

    public List<FinanceRecord> getAllRecords(User user) {
        return recordRepository.findByUserId(user.getId());
    }

    public FinanceRecord updateRecord(Long id, FinanceRecord recordDetails, User user) {
        FinanceRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
        
        if (!record.getUser().getId().equals(user.getId()) && !user.getRole().name().equals("ADMIN")) {
            throw new RuntimeException("Unauthorized to update this record");
        }

        record.setAmount(recordDetails.getAmount());
        record.setType(recordDetails.getType());
        record.setCategory(recordDetails.getCategory());
        record.setDate(recordDetails.getDate());
        record.setNotes(recordDetails.getNotes());
        
        return recordRepository.save(record);
    }

    public void deleteRecord(Long id, User user) {
        FinanceRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        if (!record.getUser().getId().equals(user.getId()) && !user.getRole().name().equals("ADMIN")) {
            throw new RuntimeException("Unauthorized to delete this record");
        }

        recordRepository.delete(record);
    }

    public SummaryResponse getSummary(User user) {
        List<FinanceRecord> records = recordRepository.findByUserId(user.getId());

        BigDecimal totalIncome = records.stream()
                .filter(r -> r.getType() == TransactionType.INCOME)
                .map(FinanceRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpenses = records.stream()
                .filter(r -> r.getType() == TransactionType.EXPENSE)
                .map(FinanceRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> categoryWiseTotals = records.stream()
                .collect(Collectors.groupingBy(
                        FinanceRecord::getCategory,
                        Collectors.reducing(BigDecimal.ZERO, FinanceRecord::getAmount, BigDecimal::add)
                ));

        return SummaryResponse.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .netBalance(totalIncome.subtract(totalExpenses))
                .categoryWiseTotals(categoryWiseTotals)
                .build();
    }
}
