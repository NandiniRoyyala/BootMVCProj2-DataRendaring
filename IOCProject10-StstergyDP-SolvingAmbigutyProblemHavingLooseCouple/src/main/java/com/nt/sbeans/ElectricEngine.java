
package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("eengine")
public class ElectricEngine implements IEngine {

	@Override
	public void startEngine() {
		System.out.println("ElectricEngine::ElectricEngine is started");
		// TODO Auto-generated method stub
	}

	@Override
	public void stopEngine() {
		// TODO Auto-generated method stub
		System.out.println("ElectricEngine:: ElectricEngine is stoped");

	}

}
