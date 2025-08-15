package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Billing;
import com.example.demo.repository.Billingrepo;
import com.example.demo.service.Billingservice;

@Service
public class Billingserviceimpl implements Billingservice {
@Autowired
private Billingrepo repo;
	@Override
	public void addbill(Billing bill) {
		repo.save(bill);
		
	}

	@Override
	public void deletebill(int id) {
		repo.deleteById(id);
		
	}

	@Override
	public List<Billing> bill() {
		// TODO Auto-generated method stu
		return repo.findAll();
	}

	
	
}
