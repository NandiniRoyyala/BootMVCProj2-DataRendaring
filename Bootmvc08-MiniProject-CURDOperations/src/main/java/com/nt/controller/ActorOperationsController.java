package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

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
}
