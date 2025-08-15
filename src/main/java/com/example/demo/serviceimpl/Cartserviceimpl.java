package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cart;
import com.example.demo.repository.Cartrepo;
import com.example.demo.service.Cartservice;
@Service

public class Cartserviceimpl implements Cartservice{
@Autowired
private Cartrepo repo;
	@Override
	public void addcart(Cart cart) {
	repo.save(cart);
		
	}

	@Override
	public void removecart(int id) {
		repo.deleteById(id);
		
	}
	
	public List<Cart> getbyuserid(int userid){
		return repo.findByUser_id(userid);
	}

}
