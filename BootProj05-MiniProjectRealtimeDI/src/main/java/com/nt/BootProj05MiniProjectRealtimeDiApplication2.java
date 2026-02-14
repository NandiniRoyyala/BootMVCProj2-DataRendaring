package com.nt;

import java.io.Closeable;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controler.EmpOperationControler;
import com.nt.model.Employee;

@SpringBootApplication
public class BootProj05MiniProjectRealtimeDiApplication2 {

	public static void main(String[] args) {
		EmpOperationControler controller=null;
		
		System.out.println("BootProj05MiniProjectRealtimeDiApplication2.main()");
		try(ConfigurableApplicationContext ctx=SpringApplication.run(BootProj05MiniProjectRealtimeDiApplication2.class, args)){
		//read the desgs from the end user
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Designation::");
		String desgs1=sc.nextLine();
		System.out.println("Enter Designation::");
		String desgs2=sc.nextLine();
		System.out.println("Enter Designation::");
		String desgs3=sc.nextLine();
		
		//get controller class obj ref
		 controller=ctx.getBean("empController",EmpOperationControler.class);
		try {
			List<Employee> list=controller.processEmployeeByDesgs(desgs1,desgs2,desgs3);
			
			list.forEach(emp->{
				System.out.println(emp);
			});

	
       System.out.println("====================");
     
	System.out.println("Enter name::");
	String name=sc.next();
	System.out.println("Enter desgs::");
	String desg=sc.next();
	System.out.println("Enter salary::");
	float salary=sc.nextFloat();
	
	
	try {
		
		
		Employee emp1=new Employee();
		emp1.setEname(name);
		emp1.setDesg(desg);
		emp1.setSalary(salary);
		String msg=controller.addEmployee(emp1);
		System.out.println(msg);
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
			
			}
		
	 catch(SQLException se) {
		se.printStackTrace();
	}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
		