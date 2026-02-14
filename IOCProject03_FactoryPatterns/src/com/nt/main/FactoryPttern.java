package com.nt.main;

import com.nt.comps.Bike;
import com.nt.factory.BikeFactory;

public class FactoryPttern {
	
	public static void main(String arge[]) {
		Bike bike=BikeFactory.orderBike("standared");
		bike.drive();
		System.out.println("Palsar Bike");
		Bike bike1=BikeFactory.orderBike("sports");
		System.out.println("__________");
		
		
	}

}
