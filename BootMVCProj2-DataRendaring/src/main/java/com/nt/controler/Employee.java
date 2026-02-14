package com.nt.controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Employee {
	@RequestMapping("/test")
	@ResponseBody
	public String Data() {
		System.out.println("Hy tumri fellow Server is runnning");
		return "Welcome";
	}

}
