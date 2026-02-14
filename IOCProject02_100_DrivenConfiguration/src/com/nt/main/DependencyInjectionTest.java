package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.WeekDayFinder;

public class DependencyInjectionTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("DependencyInjectionTest.main()(Start)");
		//create ioc container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		//get target spring bean class object ref
		WeekDayFinder finder=(WeekDayFinder)ctx.getBean("wdf");
		//invoke the b.method
		String msg=finder.showMessageOnDayOfTheWeek("rani");
		System.out.println(msg);
		
		ctx.close();
		System.out.println("DependencyInjectionTest.main()(end)");
		
		
	}
}
		
		

	


