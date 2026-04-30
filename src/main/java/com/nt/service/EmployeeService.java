package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Repository.EmployeeRepository;
import com.nt.entity.Employee;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository repo;

	public Employee saveEmployee(Employee emp) {
		return repo.save(emp);
	}
	
	 public List<Employee> getAllEmployees() {
	        return repo.findAll();
	    }
}
