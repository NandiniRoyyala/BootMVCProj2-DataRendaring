package com.nt.controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CoustomerOperationControler {
	
	@RequestMapping("/home")
	public String showHomePage() {
		System.out.println("CoustomerOperationControler.showHomePage()");
		// return LVN(logical view name)
		return "welcome";
	}

}
