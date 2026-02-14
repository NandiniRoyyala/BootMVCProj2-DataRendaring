package com.nt.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wdf")
public class WeekDayFinder {
	@Autowired// Field Injection
	private LocalDate date;  //Has-A property
	
	public WeekDayFinder() {
		System.out.println("WeekDayFinder::0-param constuctor");
	}
	
	//b.method
	
	public String showMessageOnDayOfTheWeek(String user) {
		System.out.println("WeekDayFinder.showMessageOnDayOfTheWeek()");
		// get current week day 
		int wno=date.getDayOfWeek().getValue();
		if(wno>=1 && wno<=5)
			return "Work Hard:: "+user;
		else
			return "Relax :: "+user;
	}
}
	
		
		
		
	


