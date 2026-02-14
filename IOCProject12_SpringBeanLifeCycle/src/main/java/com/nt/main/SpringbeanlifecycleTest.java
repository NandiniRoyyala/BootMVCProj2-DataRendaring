package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.Config.AppConfig;
import com.nt.sbeans.VotingEligibilityCheck;

public class SpringbeanlifecycleTest {
	
	public static void main(String args[]) {
	
	
	AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
	//get spring bean class obj
	VotingEligibilityCheck check=ctx.getBean("vec",VotingEligibilityCheck.class);
	//invoke the method
	String msg=check.FindVotingEligibility();
	System.out.println(msg);
	
	
	
	//close the container
	ctx.close();
	}
}
	
	