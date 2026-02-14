package com.nt.comp;

@Comp
public final class ElectricEngine implements IEngine {
	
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


