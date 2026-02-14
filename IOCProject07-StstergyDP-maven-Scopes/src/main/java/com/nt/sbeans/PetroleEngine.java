package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("pengine")
public class PetroleEngine implements IEngine {
	
	PetroleEngine(){
		System.out.println("P engine Constructer is called");
	}
	

	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
System.out.println("PetroleEngine::DeselEngine is Started");
	}

	@Override
	public void stopEngine() {
		// TODO Auto-generated method stub
System.out.println("PetroleEngine::DeselEngine is stoped");
	}

}
