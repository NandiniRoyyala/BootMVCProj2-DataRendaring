package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("dengine")
public class DeselEngine implements IEngine {

	@Override
	public void startEngine() {
		// TODO Auto-generated method stub
System.out.println("DeselEngine::DeselEngine is started");
	}

	@Override
	public void stopEngine() {
		// TODO Auto-generated method stub
		System.out.println("DeselEngine::DeselEngine is stoped");

	}

}
