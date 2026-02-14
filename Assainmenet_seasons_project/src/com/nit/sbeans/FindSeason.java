package com.nit.sbeans;

import java.time.LocalDate;
import java.time.LocalTime;

public class FindSeason {
	private LocalDate date;
	
	public FindSeason() {
		System.out.println("FindSeason.FindSeason()");
	}
		
		public void setDate(LocalDate date) {
			System.out.println("FindSeason.setDate()");
			this.date=date;
		}
		public String   findSeason() {
			
			System.out.println("FindSeason.showFindSeason()");
			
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


