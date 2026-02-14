package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("v")
public class Vehical {
	@Autowired
	@Qualifier("dengine")
	private IEngine engine;
	private String stoplace;
	
	
	public void Journey(String startplace,String descplace) {
		System.out.println("Journey started from::"+startplace);
		engine.startEngine();
		
		System.out.println("journey is going on from"+startplace+"to "+descplace+"-----");
		
		System.out.println("journey stoped at::"+stoplace);
		
	engine.stopEngine();
	}

}
