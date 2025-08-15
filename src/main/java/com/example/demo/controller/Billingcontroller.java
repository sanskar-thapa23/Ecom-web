package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.demo.model.Billing;
import com.example.demo.serviceimpl.Billingserviceimpl;

@Controller
public class Billingcontroller {
	
	@Autowired
	private Billingserviceimpl service;
@GetMapping("/checkout")
private String checkout() {
	return "Checkout";
}

@GetMapping("/addbilling")
private String addbill(@ModelAttribute Billing bill) {
	service.addbill(bill);
	return "redirect:/checkout";
}
}
