package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.User;
import com.example.demo.model.Wishlist;
import com.example.demo.serviceimpl.Productserviceimpl;
import com.example.demo.serviceimpl.Wishlistserviceimpl;
import com.example.demo.serviceimpl.userserviceimpl;

import jakarta.servlet.http.HttpSession;






@Controller
public class WishlistController {
	
@Autowired
private Wishlistserviceimpl service;

	@Autowired
	private Productserviceimpl pservice;
	@Autowired
	private userserviceimpl uservice;
	@GetMapping("/wishlist")
	private String wishlist(@RequestParam("id") int id,Model m,HttpSession session) {
		if(session.getAttribute("activeuser")==null) {
			return "login";
		}
		int wishcount=5;
	    Wishlist wl=new Wishlist();
	    wl.setProduct(pservice.getbyid(id));
	    User user=(User) session.getAttribute("activeuser");
	    wl.setUser(uservice.getbyid(user.getId()));
	
	    service.add(wl);
	    wishcount=wishcount+1;
	    m.addAttribute("wcount", wishcount);
	    m.addAttribute("pdlist", pservice.getall());
		return "Customerhome";
		
	}
	
	@GetMapping("/wishlisttable")
 private String gettable(Model m,HttpSession Session) {
		if(Session.getAttribute("activeuser")==null) {
			return "redirect:/login";
		}else {
		User u=(User) Session.getAttribute("activeuser");
		m.addAttribute("wlist", service.getbyuserid(u.getId()));
		return "CustomerWishlist";}
	}
	
	@GetMapping("/wishlist/delete")
	private String delete(@RequestParam("id") int id,Model m) {
		
		service.delete(id);
		m.addAttribute("wlist", service.getall());
		return "redirect:/wishlisttable";
	}
	
	
	
}
