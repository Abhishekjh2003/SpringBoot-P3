package com.EmployeeManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EmployeeManagementSystem.entity.Employee;
import com.EmployeeManagementSystem.service.EmployeeService;

@RestController
@RequestMapping("/Employee")
public class EmployeeControl {
	
	@Autowired
	private EmployeeService serv;
	
	@PostMapping("/insert")
	public Employee insertdata(@RequestBody Employee emp)
	{
		return serv.insert(emp);
	}
	
	@GetMapping("/fetch")
	public List<Employee > fetch()
	{
		return serv.fetchAll();
	}
	
	@GetMapping("/fetch/{id}")
	public Employee fetchByid(@PathVariable Long id)
	{
		return serv.findbyid(id);
	}
	
	@PutMapping("/{id}")
	public Employee updateEmployee(@PathVariable Long id,
							@RequestBody Employee emp)
	{
		return serv.updateById(id,emp);
	}
		
	@DeleteMapping("/{id}")
	public String DeleteEmployee(@PathVariable Long id)
	{
		serv.deletebyId(id);
		return "Employee is deleted";
	}
}
