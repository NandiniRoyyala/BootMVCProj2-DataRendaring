package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.sbeans.SeasonFinder;

public class DependencyInjectionText {
	
	public static void main(String args[])
	{
		FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContex.xml");
		Object obj=ctx.getBean("sf");
		SeasonFinder sf1=(SeasonFinder)obj;
		
		
		try {
			String msg=sf1.showSeasonName();
			String msg2 = sf1.showDays1();
			System.out.println("Season name::"+msg);
			System.out.println("Office"+msg2);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ctx.close();
	}
		
		
	
	

}
