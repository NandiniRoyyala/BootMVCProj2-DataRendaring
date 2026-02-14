package com.nt.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Component;


@Component("amazonService")
public class AmazonService implements ShoppingSevice {

	private final Map<String, Double> cart = new LinkedHashMap<>();

    @Override
    public void addItem(String item, double price) {
        cart.put(item, price);
    }

    @Override
    public void viewCart() {
        System.out.println("Cart Contents (Amazon):");
        cart.forEach((item, price) -> System.out.println(item + ":" + price));
    }

    @Override
    public void checkout() {
        double total = cart.values().stream().mapToDouble(Double::doubleValue).sum();
        double discount = total * 0.10;
        double finalAmount = total - discount;
        System.out.println("Subtotal:" + total);
        System.out.println("Discount (10%): " + discount);
        System.out.println("Total Payable: " + finalAmount);
        System.out.println("Delivery: Fast Delivery (within 2 days)");
        cart.clear();
    }
}

	