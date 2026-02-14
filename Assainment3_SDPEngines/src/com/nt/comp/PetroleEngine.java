package com.nt.comp;

public final  class PetroleEngine implements IEngines {
	public PetroleEngine() {
		System.out.println("PetroleEngine::0-param constructer");
	}
	@Override
	public String Journey(String startplace, String destplace) {
	    System.out.println("PetroleEngine.Journey()");
	    return "Journey started at " + startplace + ", ended at " + destplace + 
	           ". How much time taken in this place in petrol engine?";
	}


}

