//Flipkart.java(target class)
package com.nt.comp;

import java.util.Arrays;
import java.util.Random;

public class Flipkart {
	//Has A prorerty(Composition)
	private ICourier courier;
	
	
	public Flipkart() {
		System.out.println("Flipkart::0-param construter");
	}
	
	//setter method for setter in
	public void setCourier(ICourier courier) {
		System.out.println("Flipkart.setCourier()");
		this.courier=courier;
	}
// method
	public String shopping(String items[],double prices[]) {
	double billAmt=0;
	for(double p:prices)
		billAmt=billAmt+p;
	//generate psuedo random number order id
	int oid=new Random().nextInt(200000);
			//use courier service for delivery
	String msg=courier.deliver(oid);
	
	String finalMsg=Arrays.toString(items)+"are purchage having prices"+Arrays.toString(prices)+",Bill Amount is ::"+billAmt+"....."+msg;
	//return final msg
	return finalMsg;
	}
}
