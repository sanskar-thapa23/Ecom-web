package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Wishlist;
import com.example.demo.repository.Wishlistrepo;
import com.example.demo.service.WishlistService;

@Service
public class Wishlistserviceimpl implements WishlistService {
	
	@Autowired
	private Wishlistrepo repo;

	@Override
	public void add(Wishlist wishlist) {
		repo.save(wishlist);
		
		
	}

	@Override
	public List<Wishlist> getall() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Wishlist getbyid(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).get();
	}

	@Override
	public void delete(int id) {
	repo.deleteById(id);
		
	}

	@Override
	public List<Wishlist> getbyuserid(int userId) {
		// TODO Auto-generated method stub
		return repo.findByUser_id(userId);
	}


}
