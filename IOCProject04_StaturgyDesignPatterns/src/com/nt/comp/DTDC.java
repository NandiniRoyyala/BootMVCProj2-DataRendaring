//DTDC.java(dependent class1)
package com.nt.comp;

public final class DTDC implements ICourier {
	
	public DTDC() {
		System.out.println("DTDC::0-param constructor");
	}
	@Override
	public String deliver(int oid) {
		System.out.println("DTDC.deliver()");
		return oid+"order id item will be delivered using DTDC Courier Service";
	}

}
