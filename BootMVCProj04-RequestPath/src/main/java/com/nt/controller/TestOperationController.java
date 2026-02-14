package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
@RequestMapping("/test")
public class TestOperationController {
	
	@GetMapping("/report1")
	public String shoeReport2() {
		System.out.println("TestOperationController.shoeReport2()");
		return "show_report2";
	}

}
