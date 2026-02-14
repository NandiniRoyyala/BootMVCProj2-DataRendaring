package com.nt.dao;

import java.util.List;

import com.nt.model.Employee;

public interface IEmployeedao {
	
	
	public List<Employee> showEmployeesByDesgs(String desg1,String desg2,String desg3)throws Exception;
	public int insert(Employee emp)throws Exception;
public String registerEmployee(Employee emp)throws Exception;
}
