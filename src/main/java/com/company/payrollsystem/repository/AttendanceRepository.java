package com.company.payrollsystem.repository;

import com.company.payrollsystem.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    // ✅ Find all attendance records of an employee
    List<Attendance> findByEmployeeId(Long employeeId);

    // ✅ Find attendance records of an employee on a specific date
    List<Attendance> findByEmployeeIdAndDate(Long employeeId, LocalDate date);
}
