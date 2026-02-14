package com.nt.comp;

public final class DeselEngine implements IEngines {
	public DeselEngine() {
	System.out.println("DeselEngine::0-param counstructor");
	}
	@Override
	public String Journey(String startplace,String destplace ) 
	{
	System.out.println("DeselEngine.Journey()");
	return "Journey started at " + startplace + ", ended at " + destplace + 
	           ". How much time taken in this place in petrol engine?";
	}


}

	
	
		
	


