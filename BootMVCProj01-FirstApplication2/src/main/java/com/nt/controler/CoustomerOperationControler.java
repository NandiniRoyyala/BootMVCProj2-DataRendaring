package com.nt.controler;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CoustomerOperationControler {
	
	@RequestMapping("/home")
	public String showHomePage(Map<String,Object>map) {
		System.out.println("CoustomerOperationControler.showHomePage()::Show memory objact calss name::"+map.getClass());
		//add modal attributes to shared memory
		map.put("age", "18");
		map.put("System", LocalDateTime.now());
		// return LVN(logical view name)
		return "Show data";
	}

}
