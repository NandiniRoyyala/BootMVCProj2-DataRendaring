package com.nt.comp;

public final class BlueDart implements ICourier {

	public BlueDart(){
		System.out.println("BlueDart::0-param Constructor");
	}
	
	@Override
	public String deliver(int oid) {
		// TODO Auto-generated method stub
		System.out.println("BlueDart.deliver()");
		return oid+"order id items will be delivered using BlueDart Courier Services";
	}

}
