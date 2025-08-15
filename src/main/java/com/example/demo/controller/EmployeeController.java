package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Employee;
import com.example.demo.serviceimpl.DepartmentServiceimpl;
import com.example.demo.serviceimpl.Employeeserviceimpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmployeeController {
	@Autowired
	private DepartmentServiceimpl dservice;
	@Autowired
	private Employeeserviceimpl service;
	
	@GetMapping("/Employee")
private String getfrom(Model m,HttpSession Session) {
		if(Session.getAttribute("activeuser")==null) {
			return "redirect:/login";
		}
		
		m.addAttribute("dlist",dservice.getall() );
	return"EmployeeForm";
}
	@PostMapping("/Employee")
	private String postform(@ModelAttribute Employee emp) {
		service.addemp(emp);
		return "redirect:/Employee";
		
	}
	
	@GetMapping("/emplist")
	private String getlist(Model m,HttpSession Session) {
		if(Session.getAttribute("activeuser")==null) {
			return "redirect:/login";
		}
		
		m.addAttribute("elist", service.getall());
		return "Employeelist";
		
		
	}
	
	@GetMapping("/emp/delete")
	 private String delete(@RequestParam ("id") int id) {
		service.delete(id);
		return "redirect:/emplist";
	}
	
	@GetMapping("/emp/upd")
	private String update(@RequestParam("id") int id,Model m) {
		m.addAttribute("emp", service.getbyid(id));
		m.addAttribute("dlist", dservice.getall());
		return "updateempform";
	}
	@PostMapping("/emp/upd")
	private String postupdate(@ModelAttribute Employee e) {
		service.update(e);
		return"redirect:/emplist";
	}
	@GetMapping("/view")
	private String view(@RequestParam("id") int id,Model m,HttpSession Session) {
		if(Session.getAttribute("activeuser")==null) {
			return "redirect:/login";
		}else
		m.addAttribute("emodel", service.getbyid(id));
		m.addAttribute("dlist", dservice.getall());
		return "view";
		
		
		
	}
	@PostMapping("/view")
	private String postback() {
		
		return "redirect:/emplist";
		
		
	}
}
