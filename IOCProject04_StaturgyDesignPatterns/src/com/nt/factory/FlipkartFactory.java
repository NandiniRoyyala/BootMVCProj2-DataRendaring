package com.nt.factory;

import com.nt.comp.BlueDart;
import com.nt.comp.DTDC;
import com.nt.comp.Flipkart;
import com.nt.comp.ICourier;

public class FlipkartFactory {
	
	//Ststic factory method having logic to crate 
	//return target
	public static Flipkart getInstance(String courierType) {
		
		//create one of the Dependent class object
		ICourier courier=null;
		if(courierType.equalsIgnoreCase("dtdc"))
			courier=new DTDC();
		else if(courierType.equalsIgnoreCase("bDart"))
			courier=new BlueDart();
		else
			throw new IllegalArgumentException("Invalid Courier name");
		//create target class obj
		Flipkart fpkt=new Flipkart();
		
		//assign dependent class obj(courier)to target class obj
		fpkt.setCourier(courier);
		return fpkt;
			
	}

}
