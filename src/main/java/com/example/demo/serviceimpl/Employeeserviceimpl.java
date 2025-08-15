package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Employee;
import com.example.demo.repository.Employeerepo;
import com.example.demo.service.Employeeservice;
@Service
public class Employeeserviceimpl implements Employeeservice{
@Autowired
private Employeerepo repo;
	
	
	
	@Override
	public void addemp(Employee emp) {
		repo.save(emp);
	
		
	}

	@Override
	public void delete(int id) {
	repo.deleteById(id);
		
	}

	@Override
	public void update(Employee emp) {
		repo.save(emp);
		
	}

	@Override
	public Employee getbyid(int id) {
		return repo.findById(id).get();
	}

	@Override
	public List<Employee> getall() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
