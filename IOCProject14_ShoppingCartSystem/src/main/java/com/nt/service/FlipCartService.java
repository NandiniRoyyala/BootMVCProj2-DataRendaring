package com.nt.service;



import org.springframework.stereotype.Component;
import java.util.LinkedHashMap;
import java.util.Map;

@Component("flipkartService")
public final class FlipCartService implements ShoppingSevice {
    private final Map<String, Double> cart = new LinkedHashMap<>();

    @Override
    public void addItem(String item, double price) {
        cart.put(item, price);
    }

    @Override
    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            cart.forEach((item, price) -> System.out.println(item + " : ₹" + price));
        }
    }

    @Override
    public void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        double total = cart.values().stream().mapToDouble(Double::doubleValue).sum();
        double discounted = total * 0.95;
        double shippingFee = discounted >= 500 ? 0 : 50;
        double finalAmount = discounted + shippingFee;

        System.out.printf("Original Total: ₹%.2f%n", total);
        System.out.printf("After 5%% Flipkart Discount: ₹%.2f%n", discounted);
        System.out.println("Shipping Fee: ₹" + shippingFee);
        System.out.printf("Final Amount: ₹%.2f%n", finalAmount);
        System.out.println("Delivery: Standard delivery (3–5 days)");
        cart.clear();
    }
}
