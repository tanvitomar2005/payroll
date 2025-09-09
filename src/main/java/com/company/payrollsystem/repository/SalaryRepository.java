//package com.company.payrollsystem.repository;
//
//import com.company.payrollsystem.model.Salary;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface SalaryRepository extends JpaRepository<Salary, Long> {
//    Salary findByEmployeeId(Long employeeId);
//}

package com.company.payrollsystem.repository;

import com.company.payrollsystem.model.Salary;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalaryRepository extends JpaRepository<Salary, Long> {
    // ✅ Fetch all salaries for an employee
    List<Salary> findByEmployee_Id(Long employeeId);
}
