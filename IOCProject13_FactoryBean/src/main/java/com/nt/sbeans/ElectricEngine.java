package com.nt.sbeans;

public class ElectricEngine implements IEngine{
	
	
	
	public ElectricEngine() {
		System.out.println("ElectricEngine::0-param constructor");
	}
	
	@Override
	
	public void startEngine() {
		System.out.println("ElectricEngine::Electric Engine is started");
		
	}
	@Override
	public void stopEngine() {
		System.out.println("ElectricEngine::Electric Engine is stoped");
		
	}

}


