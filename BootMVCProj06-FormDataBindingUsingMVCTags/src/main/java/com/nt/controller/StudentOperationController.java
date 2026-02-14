package com.nt.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.modal.Student;

@Controller
public class StudentOperationController {
	
	@GetMapping("/")
	public String showHomePage() {
		System.out.println("StudentOperationController.showHomePage()");
		
		return "welcome";
		
	}
	
	@GetMapping("/register")//form lanuching
	public String showStudentRegistrationForm(@ModelAttribute Student st) {
		System.out.println("StudentOperationController.showStudentRegistrationForm()");
		return "student_register";
	}
	
	@PostMapping("/register")//form submition
     public String registerStudent(Map<Object,String> map,
         		                             @ModelAttribute("stud")Student st) {
		/*public String registerStudent(@ModalAttribute("stud")Student st,
		 Map<String,object>map){*/
		System.out.println("StudentOperationController.showregister()");
		System.out.println(st);
    	
    	 
    	 //write logic
    	 String result=null;
    	 if(st.getAvg()<35)
    		 result ="fail";
    	 else if(st.getAvg()<50)
    	     result="third class";
    	 else if(st.getAvg()<70)
    		 result="second class";
    	 else
    		 result="first class";
    	 
    	 map.put("resultmsg", result);
    	 //LVN
    	 return "show_result";
    	 
     }
}
