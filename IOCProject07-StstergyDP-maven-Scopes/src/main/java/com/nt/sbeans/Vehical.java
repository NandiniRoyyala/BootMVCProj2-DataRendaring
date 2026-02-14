package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component("vehical")
//@Service("vehical")
@Scope("singleton")
public class Vehical {
	@Autowired
	@Qualifier("dengine")
	private IEngine engine;
	private String stoplace;

	Vehical() {
		System.out.println("Vehicle Contructer is called");
	}

	public void Journey(String startplace, String descplace) {
		System.out.println("Journey started from::" + startplace);
		engine.startEngine();

		System.out.println("journey is going on from" + startplace + "to " + descplace + "-----");

		System.out.println("journey stoped at::" + stoplace);

		engine.stopEngine();
	}

}
