package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.Vehical;

public class StartergyDpTest {
	
	public static void main(String args[]) {
		//create ioc container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get target spring bean class obj ref
		Vehical vehical=ctx.getBean("v",Vehical.class);
		
		vehical.Journey("hyd", "goa");
		
		 ctx.close();
		
	}

}
