package com.nt.model;

public final class CartItem {
	
	private final String item;
	private final double price;
	
	public CartItem(String item, double price) {
		this.item=item;
		this.price=price;
	}

	public String getItem() {
		return item;
	}

	public double getPrice() {
		return price;
	}

	@Override
	public String toString() {
		return item+" Rs."+price; 
	}
	
	
	

}
