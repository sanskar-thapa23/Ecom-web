package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Wishlist;

public interface Wishlistrepo extends JpaRepository<Wishlist, Integer> {
	
	List<Wishlist> findByUser_id(int userId);
	

}
