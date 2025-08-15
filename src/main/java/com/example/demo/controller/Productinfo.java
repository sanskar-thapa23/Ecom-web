package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.serviceimpl.Productserviceimpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class Productinfo {
	@Autowired
	private Productserviceimpl pservice;
	
	@GetMapping("/productinfo")
	private String productinfo(@RequestParam("prodid") int prodid,@RequestParam("category") String category,HttpSession Session,Model m) {
		if(Session.getAttribute("activeuser")==null) {
			return "/login";
		}else {
			m.addAttribute("pdinfo", pservice.getbyid(prodid));
			return"Productinfo";
		}
		
		
	}

}
