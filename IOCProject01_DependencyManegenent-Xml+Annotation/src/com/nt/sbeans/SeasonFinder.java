package com.nt.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class SeasonFinder {
	private LocalDate date;
	
	public SeasonFinder() {
		System.out.println("SeasonFinder::O-arg constructor");
		
		
	}
	@Autowired
	public void setDate(LocalDate date) {
		System.out.println("SeasonFinder.setDate()");
		this.date=date;
	}
		
		public String showSeasonName() {
			System.out.println("SeasonFinder.showSeasonName()");
			
			
			int mounth=date.getMonthValue();
			if(mounth>=3 && mounth<=6)
				return "Summer Season";
			else if(mounth>=7 && mounth<=10)
				return "Rainy Season";
			else 
				return "Winter Season";
		}
		}
	


