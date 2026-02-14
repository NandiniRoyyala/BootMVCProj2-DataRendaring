package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.CustomerDetails;

@SpringBootApplication
public class BootProj09ConfigurationPropertiesApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(BootProj09ConfigurationPropertiesApplication.class, args);
		//get spring bean class obj reference
		CustomerDetails details=ctx.getBean("custdeatails",CustomerDetails.class);
		System.out.println(details);
		((ConfigurableApplicationContext) ctx).close();
	}

}
