package com.nt.main;

import java.util.Locale;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;

public class SpringI18nTest {
	
	public static void main(String args[]) {
		//create IOC Container
		
		AnnotationConfigApplicationContext ctx=
				new AnnotationConfigApplicationContext(AppConfig.class);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Language code::");
		String lang=sc.next();
		System.out.println("Enter country code::");
		String country=sc.next();
		
		
		//create local object having country code and language code
		Locale locale=new Locale(lang,country);
		
		String msg1=ctx.getMessage("welcome.msg",new String[] {},"msg1",locale);
		String msg2=ctx.getMessage("goodbye.msg",new String[] {},"msg2",locale);
		String msg3=ctx.getMessage("gap.msg",new String[] {},"msg3",locale);
		String msg4=ctx.getMessage("end.msg",new String[] {},"msg4",locale);
		System.out.println(msg1+"...."+msg2+"....."+msg3+"...."+msg4+"....");
		
		
		ctx.close();
		
		
	}

}
