package com.nt.test;

public class Printer {
	
	//private static refernce value
	private static  Printer INSTANCE;
	
	private Printer() {
		System.out.println("Printer::0-param Constructor");
	}
	//public static factory method having singleton logic
	public static Printer getInstance() {
		
	try {
		if(INSTANCE==null)
			INSTANCE=new Printer();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return INSTANCE;
	}
	//b.method
	public void printlnDate(String msg) {
		System.out.println(msg);
	
	
	}

}
