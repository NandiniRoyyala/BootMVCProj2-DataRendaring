package com.nt.sbeans;
import org.springframework.stereotype.Component;
public final class PetroleEngine implements IEngine {
	
	public PetroleEngine() {
		System.out.println("petroleEngine::0-param construtor");
	}
	@Override
	public void startEngine() {
		System.out.println("PetroEngine:: Petrole Engine is started");
	}
	
	@Override
	public void stopEngine() {
		System.out.println("PetrolEngine::Petrole Engine i stoped");
		
		
	}

}
