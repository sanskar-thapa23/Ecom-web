package com.example.demo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.userrepository;
import com.example.demo.service.userservice2;

@Service

public class userserviceimpl implements userservice2{
	
	@	Autowired
	userrepository repo;

	@Override
	public void signup(User u) {
		
		repo.save(u);
	  
		
		
	}

	@Override
	public User login(String uname, String pass) {
		// TODO Auto-generated method stub
		return repo.findByUsernameAndPassword(uname, pass);
	}

	@Override
	public User getbyid(int id) {
		return repo.findById(id).get();
	}
	

}
