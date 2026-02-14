package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeedao;
import com.nt.model.Employee;


@Service("empSerivce")
public class IEmpMngService implements Employeemanegementsevice {
	@Autowired
	//@Qualifier("mysqldao")
	private IEmployeedao empDAO;

	@Override
	public List<Employee> fetchEmployeesByDegs(String desg1, String desg2, String desg3) throws Exception {
		System.out.println("IEmpMngService.fetchEmployeesByDegs()");
		//convert given desgs to uppercaseletters
		desg1=desg1.toUpperCase();
		desg2=desg2.toUpperCase();
		desg3=desg3.toUpperCase();
		
		//use dao
		List<Employee> list=empDAO.showEmployeesByDesgs(desg1,desg2,desg3);
		
		list.forEach(emp->{
			emp.setGrossSalary(emp.getSalary()+(emp.getSalary()+emp.getSalary()*0.5f));
			
			
			
			
		});
	
		
		return list;
	}
	
	@Override
	public String  registerEmployee(Employee emp)throws Exception{
		//
		int result=empDAO.insert(emp);
		return result==0?"Employee not inserted":"Employee is iserted";
	}

}
