package com.example.demo.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.repository.Productrepo;

import jakarta.servlet.http.HttpSession;
@Controller
public class GalleryController {
	@Autowired
	private Productrepo repo;
	
	@GetMapping("/gall")
	private String getgall(Model m,HttpSession Session) {
		if(Session.getAttribute("activeuser")==null) {
			
			return"redirect:/login";
		}
		
		String[] image=new File("src/main/resources/static/images").list();
		m.addAttribute("img", image);
	return "Gallery";	
	
	}
  @GetMapping("/prodgall")
  private String getpgall(Model m,HttpSession session) {
	  m.addAttribute("pdlist", repo.findAll());
	  return"Productimage";
	  
	  
	  
  }
}
