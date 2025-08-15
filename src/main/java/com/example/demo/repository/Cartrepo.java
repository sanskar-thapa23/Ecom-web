package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Cart;
import com.example.demo.model.Wishlist;

public interface Cartrepo extends JpaRepository<Cart, Integer> {
	
	
	List<Cart> findByUser_id(int userid);
	

}
