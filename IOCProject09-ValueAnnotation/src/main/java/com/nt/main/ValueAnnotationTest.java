package com.nt.main;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.Environment;

import com.nt.sbeans.PersnolInfo;
import com.nt.sbeans.TestProperties;

public class ValueAnnotationTest {

	
	public static void main (String args[]) {
		
		//Creating IOC container
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		
		
		PersnolInfo info=ctx.getBean("Pinfo",PersnolInfo.class);
		System.out.println(info);
		
		
		System.out.println("===========================");
		Environment env=ctx.getEnvironment();
		System.out.println("per.name key value::"+env.getProperty("per.name"));
		System.out.println("os.name kayt value::"+env.getProperty("os.name"));
		System.out.println("Envirment obj class::"+env.getClass());
		
		System.out.println("=============================");
		TestProperties props=ctx.getBean("props",TestProperties.class);
		System.out.println(props);
		System.out.println("=========================");
		System.out.println("All spring beans ids "+Arrays.toString(ctx.getBeanDefinitionNames()));
		
		
		
		//close the container
		ctx.close();
	}
}
