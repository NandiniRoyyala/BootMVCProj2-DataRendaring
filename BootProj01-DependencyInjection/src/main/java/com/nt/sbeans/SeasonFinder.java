package com.nt.sbeans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component("sf")
public class SeasonFinder {
	
	@Autowired
	private LocalDate date;
	
	//b.logic
		public String   findSeason() {
			
			System.out.println("SeasonFinder.showSeasonFinder()");
			
			int mounth=date.getMonthValue();
			
			if(mounth>=1 && mounth<=4)
				return "summer";
			else if(mounth>4 && mounth<=8)
				return "winter";
			else if(mounth>8 && mounth<12)
				return "rainy";
			else
				return "season";
		}
	}


