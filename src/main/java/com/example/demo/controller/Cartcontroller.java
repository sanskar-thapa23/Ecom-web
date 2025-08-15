package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Cart;
import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.serviceimpl.Cartserviceimpl;
import com.example.demo.serviceimpl.Productserviceimpl;
import com.example.demo.serviceimpl.userserviceimpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class Cartcontroller {
	@Autowired
	private userserviceimpl uservice;
	@Autowired
	private Productserviceimpl pservice;
	@Autowired
	private Cartserviceimpl service;

	
	
	
	
	//cart button
	@GetMapping("/addtocart")
	private String addtocart(@RequestParam("id") int id,HttpSession session,Model m,@RequestParam("qty") int qty) {
		
		if(session.getAttribute("activeuser")==null) {
			return"redirect:/login";
		}else {
			
			Cart c=new Cart();
		    User u=(User) session.getAttribute("activeuser");
		    c.setProduct(pservice.getbyid(id));
		    c.setUser(uservice.getbyid(u.getId()));
		    c.setQuantity(qty);
		    Product p=pservice.getbyid(id);
		    double price= p.getPrice();
		    double total=price*qty;
		    c.setTotal(total);
		    service.addcart(c);
		    List<Cart> clist=service.getbyuserid(u.getId());
		    session.setAttribute("cartlist", clist);
		    double subtotal=0;
		    for(Cart cl:clist) {
		    	subtotal=subtotal+cl.getTotal();
		    }
		    session.setAttribute("subtotal", subtotal);
		    
		    
		return "redirect:/";
		}
		
	}

	
	@GetMapping("/cartlist")
	private String getcatrlist(Model m,HttpSession session) {
	
		   User u=(User) session.getAttribute("activeuser");
		   List<Cart> cl=service.getbyuserid(u.getId());
			
			
			session.setAttribute("cartlist", cl);
		return"Customercart";
	}
	
	
	@GetMapping("/cart/delete")
	private String removefromcart(@RequestParam("id") int id,HttpSession session) {
	   service.removecart(id);
		
		return"redirect:/cartlist";
	}

}
