package com.nt.Config;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nt.service.AmazonService;
import com.nt.service.FlipCartService;
import com.nt.service.ShoppingSevice;


@Configuration
@ComponentScan(basePackages="com.nt.servces")
public class AppConfig {
	
	@Bean
	
	public Scanner scanner() {
           return new Scanner(System.in);
}
	
	@Bean
	
	public ShoppingSevice shoppingService(Scanner scanner) {
		System.out.println("choose Plateform: 1. Amazon  2.Flipkart");
		int choise = Integer.parseInt(scanner.nextLine());
		return  (choise == 1) ? new AmazonService(): new FlipCartService();
	}
	}
