package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.utils.MailUtil;

@Controller
public class ContactController {
	
	@Autowired
	private MailUtil mailutil;

	@GetMapping("/contact")
	private String getcontact() {
		return "ContactForm";
	}
	
	@PostMapping("/contact")
	private String postcontact(@RequestParam("toEmail") String toEmail,@RequestParam("subject")String  subject,@RequestParam("message") String message) {
		mailutil.senddmail(toEmail, subject, message);
		return"ContactForm";
		
		
		
	}
}
