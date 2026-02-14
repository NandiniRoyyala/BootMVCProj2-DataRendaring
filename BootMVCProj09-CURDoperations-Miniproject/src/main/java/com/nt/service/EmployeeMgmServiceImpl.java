package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Entity.Employee;
import com.nt.repo.IEmpoyeeRepo;
@Service("empService")
public class EmployeeMgmServiceImpl implements IEmployeeMgmService {
        @Autowired
	private IEmpoyeeRepo emprepo;
	@Override
	public Iterable<Employee> getAllEmployee() {
		
		return emprepo.findAll() ;
	}
	@Override
	public String registerEmployee(Employee emp) {
		
		return "employee is saved with id value:"+emprepo.save(emp).getEmpno();
	}

}
