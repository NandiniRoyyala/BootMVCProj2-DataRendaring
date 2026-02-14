package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Company;

@SpringBootApplication
public class BootProj11YmlFileApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(BootProj11YmlFileApplication.class, args);
		
		Company company=ctx.getBean("company",Company.class);
		System.out.println(company);
		((ConfigurableApplicationContext) ctx).close();
	}

}
