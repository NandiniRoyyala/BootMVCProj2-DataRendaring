package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.nt.sbeans.Employee;

@SpringBootApplication
public class BootProj10CollectionsApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(BootProj10CollectionsApplication.class, args);
		
		Employee emp=ctx.getBean("emp",Employee.class);
		
		System.out.println(emp);
	
	}

}
