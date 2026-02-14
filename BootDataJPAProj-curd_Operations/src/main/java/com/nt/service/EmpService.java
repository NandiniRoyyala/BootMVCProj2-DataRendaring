package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee;
import com.nt.repository.IPoersonRepo;
import com.nt.runner.EmpRunner;
@Service
public class EmpService implements IEmpService {
	@Autowired
	private IPoersonRepo repo;
	

	@Override
	public List<Employee> insertAll(List<Employee> list) {
		List<Employee> saveAll = repo.saveAll(list);
		System.out.println(saveAll.toString());
		return saveAll;
	}

}
