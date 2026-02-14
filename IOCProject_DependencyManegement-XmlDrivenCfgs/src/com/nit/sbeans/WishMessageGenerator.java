package com.nit.sbeans;

import java.time.LocalTime;

public class WishMessageGenerator {
	private LocalTime time;  //HAS-A property
	
	public WishMessageGenerator(){
		System.out.println("WishMessageGenerator.WishMessageGenerator()");
		 
	}
	//setter method for setter injection(alt+shift+s,r)
	public void setTime(LocalTime time) {
		System.out.println("WishMessageGenerator.setTime()");
		this.time=time;
	}
	//b.method having b.logic
	public String showWishMessage(String user) {
		System.out.println("WishMessageGenerator.showWishMessage()");
		//get current mounth value
		int hour=time.getHour();//24 hours format
		
		//write logic to generate the wish message
		if(hour<12)
			return "Good Morning:"+user;
		else if(hour<16)
			return "Good Afternoon:"+user;
		else if(hour<20)
			return "Good Evening:"+user;
		else
			return "Good Night:"+user;
	}
}
		
	


