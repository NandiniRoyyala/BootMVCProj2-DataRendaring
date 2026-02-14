package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.java.AppConfig;
import com.nt.sbeans.CricetBat;
import com.nt.sbeans.Cricketer;


public class DependencyInjectionTest {
	public static void main(String[] args) {
		System.out.println("DependencyInjectionTest.main()(Start)");
		//create ioc container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get target spring bean class object ref
		CricetBat Runs=(CricetBat)ctx.getBean("cb");
		   Runs.setRuns(100);
		   Cricketer res=(Cricketer)ctx.getBean("ckr");
				System.out.println(res.showruns());
				
				
				ctx.close();
				System.out.println("DependencyInjectionTest.main()(end)");
		
	}

}
