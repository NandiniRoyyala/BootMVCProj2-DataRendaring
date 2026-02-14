package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.nt.sbeans.Vehicle;

@SpringBootApplication
@ImportResource("com/nt/cfgs/applicationContex.xml")
public class BootProj02StsrtergyDpApplication {

	public static void main(String[] args) {
		
		//get access to the containers
		ApplicationContext ctx=SpringApplication.run(BootProj02StsrtergyDpApplication.class, args);
		//get Spring Bean class obj ref
		Vehicle vehicle=ctx.getBean("vehicle",Vehicle.class);
		//invoke the method
		vehicle.journey("hyd", "kethernadh");
		
		//close the ioc
		
		((ConfigurableApplicationContext) ctx).close();
		
		
	}

}
