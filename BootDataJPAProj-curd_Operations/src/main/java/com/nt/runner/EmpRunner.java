package com.nt.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Employee;
import com.nt.service.EmpService;
@Component
public class EmpRunner implements CommandLineRunner{
	@Autowired
	private EmpService ser;

	@Override
	public void run(String... args) throws Exception {
		Employee e1 = new Employee(101,"aaa", 10000, "hyd");
		Employee e2 = new Employee(101,"aaa", 10000, "hyd");
		Employee e3 = new Employee(101,"aaa", 10000, "hyd");
		Employee e4 = new Employee(101,"aaa", 10000, "hyd");
		  List<Employee> insertAll = ser.insertAll(List.of(e1,e2,e3,e4));
		  System.out.println(insertAll);
		
	}

}
