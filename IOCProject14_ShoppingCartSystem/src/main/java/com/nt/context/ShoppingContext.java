package com.nt.context;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.service.ShoppingSevice;

@Component
public final class ShoppingContext {
	
	private final ShoppingSevice shoppingSevice;
	    
	
	@Autowired
	public ShoppingContext(ShoppingSevice shoppingService) {
		this.shoppingSevice=shoppingService;
		
	}
	public void addItem(String item,double price) {
		shoppingSevice.addItem(item,price);
	}
	public void viewCart() {
		shoppingSevice.viewCart();
	}
	public void checkout() {
		shoppingSevice.checkout();
	}

}
