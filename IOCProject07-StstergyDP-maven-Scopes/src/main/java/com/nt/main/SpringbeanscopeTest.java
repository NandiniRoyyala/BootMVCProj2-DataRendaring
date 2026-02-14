package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.Vehical;

public class SpringbeanscopeTest {
	
	public static void main(String args[]) {
		//create ioc container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get target spring bean class obj ref
		Vehical vehical1=ctx.getBean("vehical",Vehical.class);
		Vehical vehical2=ctx.getBean("vehical",Vehical.class);
		System.out.println(vehical1.hashCode()+"  "+vehical2.hashCode());
		System.out.println("vehical1==vehical2?"+(vehical1==vehical2));
		
	}

}
