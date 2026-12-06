package com.restrt.RestTail.repositories;

import com.restrt.RestTail.entities.Employees;
import com.restrt.RestTail.enums.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeesRepository extends JpaRepository<Employees, Long> {

    List<Employees> findByEmployeeType(EmployeesType employeeType);

    List<Employees> findByUserId(Long userId);
}
