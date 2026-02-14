package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("v")
public class Vehical {
	
	private final PetroleEngine pEngine;
	//@Autowired
	//@Qualifier("${engg.id}")---->place holders can not be place without @ValueAnnotation
	//@Qualifier(@Value("${engg.id}"))//invalid because @value annotation can not be merged with another annotation
	//@Value("${engg.id}")
	//private String id;
	
	//@Qualifier(id)//invalid because variables can not be passed in the @Qualifier Annotation
	@Autowired
	@Qualifier("motor")
	private IEngine engine;//HAS-A property
	
	
	Vehical(PetroleEngine pEngine){
		this.pEngine=pEngine;
		
	}
	
	public void Journey(String startplace,String descplace) {
		System.out.println("Journey started from::"+startplace);
		engine.startEngine();
		
		System.out.println("journey is going on from"+startplace+"to "+descplace+"-----");
		System.out.println("jorney is Stoped at::"+descplace);
		
		
	engine.stopEngine();
	}

}
