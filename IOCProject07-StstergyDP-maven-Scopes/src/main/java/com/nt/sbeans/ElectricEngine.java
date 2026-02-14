
package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("eengine")
public class ElectricEngine implements IEngine {
	ElectricEngine(){
		System.out.println("Eengine Constructer is called");
	}
	
	

	@Override
	public void startEngine() {
		System.out.println("ElectricEngine:: DeselEngine is started");
		// TODO Auto-generated method stub
	}

	@Override
	public void stopEngine() {
		// TODO Auto-generated method stub
		System.out.println("ElectricEngine:: DeselEngine is stoped");

	}

}
