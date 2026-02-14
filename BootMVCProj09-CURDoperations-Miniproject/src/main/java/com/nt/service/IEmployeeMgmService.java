package com.nt.service;

import com.nt.Entity.Employee;

public interface IEmployeeMgmService {
	public Iterable<Employee> getAllEmployee();
	public String registerEmployee(Employee emp);

}
