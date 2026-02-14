package com.nt.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.nt.service.IWishmesgservice;

@Controller
@RequestMapping("/wish")
public class WishMesgOperationsController {
	@Autowired
	private IWishmesgservice service;

	@GetMapping("/")
	public String showHomePage() {
		System.out.println("WishMesgOperationsController.showHomePage()");
		//return LVN
		return "welcome";
	}
	@RequestMapping("/season")
	public String showWishMessage(Map<String,Object> map) {
		//use service
		String msg=service.showwishmessage();
		//add modal attributes(simpl evalues)
		map.put("name", "rani");
		map.put("age",30);
		//add modal attributes(array,collections)
		map.put("nickNames", new String[] {"bunny","bonny","lucky","bablu","Ammu"});
		map.put("friends", List.of("sindhi","siri","trivani","asha"));
		map.put("phones",Set.of(34567889,987654345,98765456));
		map.put("idDetails",Map.of("Addhar", 765456789,"Votreid", 758877, "panNo", 766678));
		//keep the results in the shared memory as modal attribute
		map.put("resultmsg", msg);
		// LVN
		return "display";
	}
		
		/*@RequestMapping({"/report1","/report2","/report3"})
		public String showReport1()throws Exception{
			return "show_report1";*/
	
		
		/*@RequestMapping("/REQUEST1")
		public String showReport2()throws Exception{
			return "show_report2";*/
	//@RequestMapping(value="/report1",method=RequestMethod.GET)
	@GetMapping("/report1")
	public String showReport1()throws Exception{
		System.out.println("WishMesgOperationsController.showReport1()");
		return "show_report1";
	}
	
		//@RequestMapping(value="/report2",method=RequestMethod.POST)
		@GetMapping("/report1")
	public String showReport2()throws Exception{
			System.out.println("WishMesgOperationsController.showReport2()");
			return "show_report2";
		}
	}