package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbeans.WishMessageGenerator;

public class DependencyInjectionTest {

	
	 public static void main(String args[]) {
		 System.out.println("DependencyinjectionTest.main() (start)");
		 //create IOC container
		 FileSystemXmlApplicationContext ctx= new FileSystemXmlApplicationContext("src/com/nit/config/applicationContext.xml");
		 //get target spring bean class obj ref
		 Object obj=ctx.getBean("wmg");
		 //type casting
		 WishMessageGenerator generator=(WishMessageGenerator)obj;
		 //invoke the b.method
		 String msg=generator.showWishMessage("nandini");
		 System.out.println(msg);
		 //close container
		 ctx.close();
		 System.out.println("DependencyInjectionTest.main()(end)");
	 
	 }
}
