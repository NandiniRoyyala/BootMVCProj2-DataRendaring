package com.nt.service;

import java.util.List;

import com.nt.model.Employee;

public interface IEmployeemanegementsevice {
	public List<Employee> fetchEmployeesByDegs(String desg1,String desg2,String desg3)throws Exception;
	public String registerEmployee(Employee e )throws Exception;

}
