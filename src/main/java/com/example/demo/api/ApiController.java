package com.example.demo.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.Employee;
import com.example.demo.model.Product;
import com.example.demo.repository.Productrepo;
import com.example.demo.serviceimpl.Employeeserviceimpl;

@RestController
public class ApiController {

	@Autowired
	private Employeeserviceimpl service;
	@Autowired
	private Productrepo repo;
	
	@GetMapping("/api/emp/list")
	private List<Employee> getall() {
		return service.getall();
			
		
	}
	@PostMapping("/api/emp/add")
	private String add(@RequestBody Employee emp) {
		service.addemp(emp);
		return "added success";
	}
	@GetMapping("/api/emp/{id}")
	private Employee getbyid(@PathVariable int id) {
		return service.getbyid(id);
	}
	@DeleteMapping("/api/empdelete/{id}")
	
	private String delete(@PathVariable int id) {
		
		service.delete(id);
		return "deleted successfully";
		
		
	}
	
	@PutMapping("/api/emp/update")
	private String update(@RequestBody Employee emp) {
		service.update(emp);
		return"updated successfully";
	}
	
	@GetMapping("/api/prod/j20")
	private String jsontoobj() {
		
		RestTemplate temp=new RestTemplate();
		Product[] plist=temp.getForObject("https://fakestoreapi.com/products", Product[].class);
		repo.saveAll(List.of(plist));
		return"success";
	}
}
