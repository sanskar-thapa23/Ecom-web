package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Cart;
import com.example.demo.model.User;
import com.example.demo.service.Productservice;
import com.example.demo.serviceimpl.Cartserviceimpl;
import com.example.demo.serviceimpl.userserviceimpl;

import jakarta.servlet.http.HttpSession;


@Controller
public class usercontroller {
	
	@Autowired
	private Cartserviceimpl cservice;
	
	@Autowired
	userserviceimpl service;
	@Autowired
	private Productservice pservice;
	
	
	@GetMapping("/myaccount")
	
	private String myacc(HttpSession session) {
		if(session.getAttribute("activeuser")==null) {
			return "redirect:/login";
		}else {
	     
			session.getAttribute("activeuser");
			return "Myaccount";
					
			
		}
		
		
	}
	

	
	
	
	
	
	@GetMapping(value={"/","/prod/category"})
	
	private String getindex(@RequestParam(value="category",required=false) String category,HttpSession session) {
		if(category!=null) {
			session.setAttribute("pdlist", pservice.getbycategory(category));
			}else {
		session.setAttribute("pdlist", pservice.getall());
			}
		
		return "Customerhome";
	}
	@GetMapping({"/login"})
	private String getlogin() {
		return "login";
	}
	
	@GetMapping("/signup")
	private String getsignup() {
		return "signup";
	}
	
	@PostMapping("/signup")
		private String postSignup(@ModelAttribute User u,Model m) {
		
		u.setPassword(DigestUtils.md5DigestAsHex(u.getPassword().getBytes()));
		
		service.signup(u);
		
		return"login";
		
	}
	
	@PostMapping("/login")
	private String postlogin(@ModelAttribute User u ,HttpSession Session,Model m) {
		
		u.setPassword(DigestUtils.md5DigestAsHex(u.getPassword().getBytes()));
		User user=service.login(u.getUsername(), u.getPassword());
		if(user!=null) {
         Session.setAttribute("activeuser", user);
         Session.setMaxInactiveInterval(400);
         
         List<Cart> cl=cservice.getbyuserid(user.getId());
         double subtotal=0;
         for(Cart c:cl) {
        	 subtotal=subtotal+c.getTotal();
         }
         
         Session.setAttribute("cartlist",cservice.getbyuserid(user.getId()) );
       Session.setAttribute("subtotal", subtotal);
         if(user.getRole().equals("Customer")) {
      
			return "Customerhome";}
         else
        	 return"home";
		}
		
		m.addAttribute("error", "Incorrect Username or Pasword");
		return "Login";
		
		}
	
	@GetMapping("/logout")
	
	public String logout(HttpSession Session) {
		Session.invalidate();
		return "login";
		
	}
	
	@GetMapping("/home")
	private String home() {
		return "home";
	}
	
	@GetMapping("/profile")
	private String getprofile() {
		return "Profile";
	}
	
	@GetMapping("/logoutcustomer")
	private String clogout(HttpSession Session) {
		Session.invalidate();
		return"redirect:/";
	}
}

