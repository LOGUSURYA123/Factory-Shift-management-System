package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryService {
    
    @Autowired
    private DailyAttendanceSummaryRepository repository;
    
    public DailyAttendanceSummary save(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }
    
    public Page<DailyAttendanceSummary> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }
    
    public Page<DailyAttendanceSummary> findByEmployeeCodeAndDateRange(
            String employeeCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return repository.findByEmployeeCodeAndDateBetween(employeeCode, startDate, endDate, pageable);
    }
}
