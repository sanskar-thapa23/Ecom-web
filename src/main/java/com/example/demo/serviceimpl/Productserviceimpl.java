package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Product;
import com.example.demo.repository.Productrepo;
import com.example.demo.service.Productservice;
@Service
public class Productserviceimpl implements Productservice {
@Autowired 
private Productrepo prepo;
	@Override
	public List<Product> getall() {
		
		return prepo.findAll();
	}

	@Override
	public Product getbyid(int id) {
		return prepo.findById(id).get();
		
	}

	@Override
	public List<Product> getbycategory(String category) {
		return prepo.findByCategory(category);
	}

}
