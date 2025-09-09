//package com.company.payrollsystem.controller;
//
//import com.company.payrollsystem.model.Salary;
//import com.company.payrollsystem.service.SalaryService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/salaries")
//public class SalaryController {
//
//    private final SalaryService salaryService;
//
//    public SalaryController(SalaryService salaryService) {
//        this.salaryService = salaryService;
//    }
//
//    @PostMapping
//    public Salary createSalary(@RequestBody Salary salary) {
//        return salaryService.saveSalary(salary);
//    }
//
//    @GetMapping
//    public List<Salary> getAllSalaries() {
//        return salaryService.getAllSalaries();
//    }
//
//    @GetMapping("/{employeeId}")
//    public Salary getSalaryByEmployeeId(@PathVariable Long employeeId) {
//        return salaryService.getSalaryByEmployeeId(employeeId);
//    }
//}

package com.company.payrollsystem.controller;

import com.company.payrollsystem.model.Salary;
import com.company.payrollsystem.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
public class SalaryController {

    @Autowired
    private SalaryService salaryService;

    // ✅ Add new salary
    @PostMapping
    public ResponseEntity<Salary> createSalary(@RequestBody Salary salary) {
        Salary savedSalary = salaryService.saveSalary(salary);
        return ResponseEntity.ok(savedSalary);
    }

    // ✅ Get all salaries
    @GetMapping
    public List<Salary> getAllSalaries() {
        return salaryService.getAllSalaries();
    }

    // ✅ Get all salaries for one employee
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Salary>> getSalariesByEmployeeId(@PathVariable Long employeeId) {
        List<Salary> salaries = salaryService.getSalariesByEmployeeId(employeeId);
        if (salaries.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(salaries);
    }
}
