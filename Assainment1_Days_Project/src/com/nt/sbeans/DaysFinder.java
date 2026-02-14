package com.nt.sbeans;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


	@Component("df")
	public class DaysFinder {
		private LocalDate day;
		
		public DaysFinder() {
			System.out.println("DaysFinder::O-args constructor");
			
		}
	   @Autowired
		public void setDate(LocalDate day) {
			System.out.println("DaysFinder.setDay()");
			this.day=day;
		}
		public String showDays1() {
			System.out.println("DaysFinder.showDays()");
			
			
			 DayOfWeek day1 = day.getDayOfWeek();

			   //     switch (day1) {
		       //     case SATURDAY:
			     //       case SUNDAY:
			       //         return "ENJOY THE WEEKEND TUMRI FELLOW";
			         //   default:
			           //     return "Working Days. Go to office, Ra BABU.";
			
			 if (day1 == DayOfWeek.SATURDAY || day1 == DayOfWeek.SUNDAY) {
	           	 return "ENJOY THE WEEKEND TUMRI FELLOW";
	           }
	           else {
	           	 return "Working Days. Go to office, Ra BABU.";
	           }
		    
			
			}
		
}
	


