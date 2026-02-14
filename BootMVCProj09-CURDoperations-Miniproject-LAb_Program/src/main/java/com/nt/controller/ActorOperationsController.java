package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nt.VO.ActorVO;
import com.nt.service.ActorEntityService;

@Controller
public class ActorOperationsController {
	
	@Autowired
	private ActorEntityService actorService;
	
	@GetMapping("/")
	public String showHomePage()
	{
		return "welcome";
	}
	
	@GetMapping("/report")
	public String showReport(Map<String,Object> map)
	{
		List<ActorVO> list=actorService.showAllActors();
		map.put("listVO", list);
		return "show_report";
	}
	
	@GetMapping("/register")
	public String showAddActorFormPage(@ModelAttribute("actor11") ActorVO vo)
	{
		System.out.println("ActorOperationsController.showAddActorFormPage()"+vo);
		
		return "register_actor_form";
	}
	
	@PostMapping("/register")
	public String registerActor(Map<String,Object>  map,@ModelAttribute("actor11") ActorVO vo)
	{
		//use service
		System.out.println(vo+"Actor service class register method");
		String msg=actorService.registerActor(vo);
		List<ActorVO> listVO=actorService.showAllActors();
		//keep the results in model attributes
		map.put("resultMsg", msg);
		map.put("listVO", listVO);
		
		//return LVN
		return "show_report";
	}
}
