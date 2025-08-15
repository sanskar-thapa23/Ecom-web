package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
@Service
public interface Employeeservice {
	 void addemp(Employee emp);
	void delete(int id);
	void update(Employee emp);
	Employee getbyid(int id);
	List<Employee> getall();
}
