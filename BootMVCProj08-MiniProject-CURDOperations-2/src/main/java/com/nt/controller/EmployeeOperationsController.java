package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.nt.entity.Employee;
import com.nt.service.IEmployeeMgmService;
import com.nt.vo.EmployeeVO;

@Controller
public class EmployeeOperationsController {
	@Autowired
	private IEmployeeMgmService service;
	@GetMapping("/")
	public String Home() {
		return "home";
	
	}
	
     @GetMapping("/report")
public String showEmployeereport(Map<String,Object> map) {
    	 //use service
    	    List<EmployeeVO> list=service.showAllEmployee();
    	 //put result in modal attribute
    	 map.put("listVO",list);
    	 return "show_report";
     }
     

}
