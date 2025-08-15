package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.User;

public interface userrepository extends JpaRepository<User, Integer> {
	
	User findByUsernameAndPassword(String uname,String pass);
	
	
	

}
