package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.sbeans.Student;

@SpringBootApplication
public class BootProj08ValueAnnotationSpelApplication {

	public static void main(String[] args) {
		ApplicationContext ctx=SpringApplication.run(BootProj08ValueAnnotationSpelApplication.class, args);
		//get spring bean class obj
		Student stud=ctx.getBean("stud",Student.class);
		System.out.println(stud);
		//close the container
		((ConfigurableApplicationContext) ctx).close();
		
	}

}
