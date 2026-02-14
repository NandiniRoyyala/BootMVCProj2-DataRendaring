package com.nt.sbeans;

import org.springframework.stereotype.Component;

@Component("cb")
public class CricetBat {
	private int runs;
	public CricetBat() {
		System.out.println("CrecetBat::0-param construtor");
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	
}
