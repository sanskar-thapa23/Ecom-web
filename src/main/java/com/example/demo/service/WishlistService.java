package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Wishlist;

public interface WishlistService {
	void add(Wishlist wishlist);
	List<Wishlist> getall();
	Wishlist getbyid(int id);
	void delete(int id);
	List<Wishlist>getbyuserid(int userId);
	

}
