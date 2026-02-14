package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbeans.FindSeason;

public class DependencyInjectionTest {

	
	 public static void main(String args[]) {
		 System.out.println("DependencyinjectionTest.main() (start)");
		 //create IOC container
		 FileSystemXmlApplicationContext ctx= new FileSystemXmlApplicationContext("src/com/nit/config/applicationContext.xml");
		 //get target spring bean class obj ref
		 Object obj=ctx.getBean("FS");
		 //type casting
		 FindSeason season=(FindSeason)obj;
		 //invoke the b.method
		 String mounth=season.findSeason();
				 System.out.println(mounth);
		
		 //close container
		 ctx.close();
		 System.out.println("DependencyInjectionTest.main()(end)");
	 
	 }
}
