package com.nt.main;


import com.nt.Config.AppConfig;
import com.nt.context.ShoppingContext;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public final class ShoppingApplication {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        ShoppingContext shoppingContext = context.getBean(ShoppingContext.class);
        Scanner scanner = context.getBean(Scanner.class);

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Item to Cart");
            System.out.println("2. View Cart");
            System.out.println("3. Checkout");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter item name: ");
                    String item = scanner.nextLine();
                    System.out.print("Enter item price: ");
                    double price = Double.parseDouble(scanner.nextLine());
                    shoppingContext.addItem(item, price);
                    break;
                case "2":
                    shoppingContext.viewCart();
                    break;
                case "3":
                    shoppingContext.checkout();
                    break;
                case "4":
                    System.out.println("Thank you for shopping!");
                    context.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
