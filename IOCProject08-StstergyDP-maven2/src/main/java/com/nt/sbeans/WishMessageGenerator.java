package com.nt.sbeans;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("Wmg")
@Scope("singleton")
public class WishMessageGenerator {
	
	private LocalDateTime dt;
	
	
	public  WishMessageGenerator() {
		System.out.println(" WishMessageGenerator:");
		
	}

}
