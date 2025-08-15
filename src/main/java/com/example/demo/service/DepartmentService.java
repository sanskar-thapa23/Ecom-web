package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Department;

public interface DepartmentService {
	
	void adddep(Department dep);
	void updatedep(Department dep);
     void deletedep(int id);
     List<Department> getall();
}
