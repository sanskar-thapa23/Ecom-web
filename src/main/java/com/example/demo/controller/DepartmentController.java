package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Department;
import com.example.demo.serviceimpl.DepartmentServiceimpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class DepartmentController {
	@Autowired
	private DepartmentServiceimpl service;
@GetMapping("/Department")
private String getdepartment(HttpSession Session) {
	if(Session.getAttribute("activeuser")==null) {
		return "redirect:/login";
	}
	return "departmentform";
}
	@PostMapping("/Department")
    private String postdept(@ModelAttribute Department dep ,Model m) {
		service.adddep(dep);
		
		return "redirect:/Department";
		
		
		
	}
	
	@GetMapping("/deplist")
	private String getlist(Model m,HttpSession Session) {
		if(Session.getAttribute("activeuser")==null) {
			return "redirect:/login";
		}
		m.addAttribute("dlist", service.getall());
	return "departmentlist";
	}
	
	@GetMapping("/dept/delete")
	
	private String delete(@RequestParam ("id") int id) {
		service.deletedep(id);
		return "redirect:/deplist";
		
		
	}
	@GetMapping("/dept/upd")
	
	private String getupdate(@RequestParam("id") int id,Model m) {
		
		m.addAttribute("dModel",service.getbyid(id));
		return "updateform";
		
	}
	
	@PostMapping("/dept/upd")
 private String postupdate(@ModelAttribute Department d) {
		
		service.updatedep(d);
		
		return "redirect:/deplist";
		
	 
	 
 }
	
}
