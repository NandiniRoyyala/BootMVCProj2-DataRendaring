package com.nt.main;

import com.nt.comp.Flipkart;
import com.nt.factory.FlipkartFactory;

public class StatergyDPTest {

	public static void main(String[] args) {
		
//get target class ref from factory pattern
		Flipkart fpkt=FlipkartFactory.getInstance("dtdc");
		//invokr the b.method
		String msg=fpkt.shopping(new String[] {"dhothi-kurtha","sweets","Ugadhi pachhadi"}, new double[] {3000.0,1000,500});
		System.out.println(msg);
		
		
				
		
	}

}
