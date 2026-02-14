package com.nt.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.nt.Entity.Employee;
import com.nt.service.IEmployeeMgmService;
@Controller
public class EmployeeOperationsController {
	@Autowired
	private IEmployeeMgmService empservice;
	
	
	@GetMapping("/")
	public String show() {
		return "home";
	}
	
	
   @GetMapping("/emp_report")
   public String showEmployeeReport(Map<String,Object>map) {
	//use service
	Iterable<Employee> itemps=empservice.getAllEmployee();
	//put result in modal Attribute
	map.put("empslist", itemps);
	//return LVN
	return "show_employee_report";
}
   
   @GetMapping("/emp_add")//for form launchinh
   public String showFormForsaveEmployee(@ModelAttribute("emp")Employee emp) {
	   //return LVN
	   return "register_employee";
   }
   
}
