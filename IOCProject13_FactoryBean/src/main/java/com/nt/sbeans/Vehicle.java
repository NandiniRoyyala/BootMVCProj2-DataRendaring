//vehicle.java
package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.*;
@Component("vehicle")
public class Vehicle {
	
	@Autowired
	private IEngine engine;
	
	
	//b.method
	public void jorney(String startPlace,String destPlace) {
		System.out.println("Journey started from::"+startPlace);
		engine.startEngine();
		
		System.out.println("-----Journey is going on--form"+startPlace+" to "+destPlace+"----------");
	System.out.println("Journey stopped at::"+destPlace);
		engine.stopEngine();
	}
}
