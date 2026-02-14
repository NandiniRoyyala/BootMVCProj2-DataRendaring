package com.nt.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Employee;
import com.nt.service.IEmpMngService;

@Controller("empController")
public class EmpOperationControler {
	
	@Autowired
	private IEmpMngService empService;
	
	public List<Employee> processEmployeeByDesgs(String desg1,String desg2,String desg3)throws Exception{
		System.out.println("EmpOperationControler.processEmployeeByDesgs()");
		List<Employee> list=empService.fetchEmployeesByDegs(desg1,desg2,desg3);
		
		return list;
		
		
	}
	
	public String addEmployee(Employee emp)throws Exception{
		String msg=empService.registerEmployee(emp);
		return msg;
	}
	

}
