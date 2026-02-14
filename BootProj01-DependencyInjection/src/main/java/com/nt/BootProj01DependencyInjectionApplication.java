package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.SeasonFinder;

@SpringBootApplication
public class BootProj01DependencyInjectionApplication {
	
	
	@Bean(name="date")
public LocalDate createDte() {
		
	return LocalDate.now();
	}

	public static void main(String[] args) {
		//get access to ioc container
		ApplicationContext ctx=
		SpringApplication.run(BootProj01DependencyInjectionApplication.class, args);
		
		//get target spring bean class obj
		SeasonFinder finder=ctx.getBean("sf",SeasonFinder.class);
		//invoke the b.methods
		String msg=finder.findSeason();
		System.out.println(msg);
		
		
		//close the IOC container
		((ConfigurableApplicationContext) ctx).close();
	}

}
