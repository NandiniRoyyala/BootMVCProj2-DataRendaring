package com.nt.service;



import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class WishmsgserviceImpl implements IWishmesgservice {

	@Override
	public String showwishmessage() {
		//get current hour of the day
		LocalTime time=LocalTime.now();
		int hour=time.getHour();
		if(hour<12)
			return "GoodMornig";
		else if(hour<16)
			return "GoodAfternoon";
		else if(hour<20)
			return "GoodEviening";
		else
			return "Goodnight";
		
		
		
	}

}
