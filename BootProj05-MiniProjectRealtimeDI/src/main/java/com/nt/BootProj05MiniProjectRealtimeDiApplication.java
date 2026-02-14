package com.nt;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controler.EmpOperationControler;
import com.nt.model.Employee;

@SpringBootApplication
public class BootProj05MiniProjectRealtimeDiApplication {

	public static void main(String[] args) {
		//ApplicationContext ctx=SpringApplication.run(BootProj05MiniProjectRealtimeDiApplication.class, args);
		//read the desgs from the end user
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Designation::");
		String desgs1=sc.nextLine();
		System.out.println("Enter Designation::");
		String desgs2=sc.nextLine();
		System.out.println("Enter Designation::");
		String desgs3=sc.nextLine();
		ApplicationContext ctx=SpringApplication.run(BootProj05MiniProjectRealtimeDiApplication.class, args);	
		//get controller class obj ref
		EmpOperationControler controller=ctx.getBean("empController",EmpOperationControler.class);
		try {

			List<Employee> list=controller.processEmployeeByDesgs(desgs1,desgs2,desgs3);
			
			list.forEach(emp->{
				System.out.println(emp);
			});
		}
			catch(Exception e) {
				e.printStackTrace();
			}
//close the ioc 
		((ConfigurableApplicationContext) ctx).close();
				
		
		}
		
		
		
		
	}


