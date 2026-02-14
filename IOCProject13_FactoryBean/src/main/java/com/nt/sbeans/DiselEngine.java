package com.nt.sbeans;

public class DiselEngine implements IEngine {
	
    public DiselEngine() {
    	System.out.println("DiselIEngine::0-param constructor");
    }
    
    @Override
    public void startEngine() {
    	System.out.println("DeselEngine::Diesel Engine is started");
    }
    @Override
    public void stopEngine() {
    	System.out.println("DeselIEngine::Disel Engine is stopped");
    }
    }

