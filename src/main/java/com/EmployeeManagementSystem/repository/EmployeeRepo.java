package com.EmployeeManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EmployeeManagementSystem.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
	
	

}
