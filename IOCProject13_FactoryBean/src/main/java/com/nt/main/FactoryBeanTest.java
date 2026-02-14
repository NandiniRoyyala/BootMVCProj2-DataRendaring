package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.IEngine;
import com.nt.sbeans.Vehical;
import com.nt.sbeans.Vehicle;

public class FactoryBeanTest {
	
	
	public static void main(String args[]) {
		//IOC container create
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get spring bean class obj ref
		Vehical vehical=ctx.getBean("vehical",Vehical.class);
		vehical.Journey("hyd", "ooty");
		
		System.out.println("========================");
		IEngine engg=ctx.getBean("eFactory",IEngine.class);
		System.out.println("engg type::"+engg.getClass());
		
		//close the container
		ctx.close();
		
	}

}
