package com.company.payrollsystem.service;

import com.company.payrollsystem.model.Salary;
import com.company.payrollsystem.repository.SalaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalaryService {

    @Autowired
    private SalaryRepository salaryRepository;

    // Save salary
    public Salary saveSalary(Salary salary) {
        return salaryRepository.save(salary);
    }

    // Get all salaries
    public List<Salary> getAllSalaries() {
        return salaryRepository.findAll();
    }

    // ✅ Get salaries by employee id
    public List<Salary> getSalariesByEmployeeId(Long employeeId) {
        return salaryRepository.findByEmployee_Id(employeeId);
    }
}
