package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	
	
	@Autowired
	@Qualifier("dEngine")
    private IEngine engg;
	
	public void journey(String startPlace,String endPlace) {
		engg.startEngine();
		
		
		System.out.println("journey is going on");
		
		engg.endEngine();
		System.out.println("Vehicle.journey()(Jounery stopped at::)"+endPlace);
	}

}
