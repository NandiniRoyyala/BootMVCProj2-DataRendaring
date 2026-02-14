package com.nt.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("ckr")
public class Cricketer {
	@Autowired
	private CricetBat cb;
	public String showruns() {
		int runs=cb.getRuns();
	
		if(runs>0&&runs<50)
			return "Runs";
			else   if(runs>=50 && runs<100)
			return "Half Century";
		else if(runs>=100&&runs<150)
			return " Century";
		else
			return "Duck Out";              
	}
}
