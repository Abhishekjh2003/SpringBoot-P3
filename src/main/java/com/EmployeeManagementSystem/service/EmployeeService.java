package com.EmployeeManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.EmployeeManagementSystem.entity.Employee;
import com.EmployeeManagementSystem.repository.EmployeeRepo;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepo repo;
		
	//inserting 
	public Employee insert(Employee emp)
	{
		return repo.save(emp);
	}
	
	public List<Employee> fetchAll()
	{
		return repo.findAll();
	}
	
	public Employee findbyid(@PathVariable Long id)
	{
		return repo.getById(id);
	}
	
	public Employee updateById(Long id, Employee emp) {

	    Employee existing = repo.findById(id).orElse(null);

	    if (existing != null) {
	        existing.setName(emp.getName());
	        existing.setEmail(emp.getEmail());

	        return repo.save(existing);
	    }

	    return null;
	}
	
	public void deletebyId(Long id)
	{
		repo.deleteById(id);
	}
}
