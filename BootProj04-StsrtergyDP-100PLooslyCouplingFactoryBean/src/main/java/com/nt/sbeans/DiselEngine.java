package com.nt.sbeans;

import org.springframework.stereotype.Component;

//@Component("dEngine")
public class DiselEngine implements IEngine {
	
	@Override
	public void startEngine() {
		System.out.println("DiselEngine.startEngine()");
	}
	
	
	@Override
	public void endEngine() {
		System.out.println("DiselEngine.endEngine()");
	}
	
	}
 
	
	

