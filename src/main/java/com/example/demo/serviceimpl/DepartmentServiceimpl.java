 package com.example.demo.serviceimpl;
 
 import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Department;
import com.example.demo.repository.DepartmentRepo;
import com.example.demo.service.DepartmentService;

@Service

public class DepartmentServiceimpl implements DepartmentService {
	
	@Autowired
	 private DepartmentRepo deprepo;
	
	
	public Department getbyid(int id) {
		
		return deprepo.getById(id);
	}

	@Override
	public void adddep(Department dep) {
		deprepo.save(dep);
		
	}

	@Override
	public void updatedep(Department dep) {
		// TODO Auto-generated method stub
		deprepo.save(dep);
		
	}

	@Override
	public void deletedep(int id) {
		deprepo.deleteById(id);
		
	}

	@Override
	public List<Department> getall() {
		// TODO Auto-generated method stub
		return deprepo.findAll();
	}
}
