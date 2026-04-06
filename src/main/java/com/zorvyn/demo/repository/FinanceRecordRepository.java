package com.zorvyn.demo.repository;

import com.zorvyn.demo.model.FinanceRecord;
import com.zorvyn.demo.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FinanceRecordRepository extends JpaRepository<FinanceRecord, Long> {
    List<FinanceRecord> findByUserId(Integer userId);
    List<FinanceRecord> findByUserIdAndType(Integer userId, TransactionType type);
    List<FinanceRecord> findByUserIdAndCategory(Integer userId, String category);
}
