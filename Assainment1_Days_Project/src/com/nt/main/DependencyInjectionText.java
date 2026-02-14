package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.DaysFinder;

public class DependencyInjectionText {
	
	public static void main(String args[])
	{
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/nt/cfgs/application.xml");
		Object obj=ctx.getBean("df");
		DaysFinder days=(DaysFinder)obj;
		
		
		try {
			
			String msg = days.showDays1();
			
			System.out.println("Office"+msg); 
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ctx.close();
	}
		
		
	
	

}

