package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Employee;
import com.nt.repository.IEmployeeRepository;
import com.nt.vo.EmployeeVO;
@Service
public class EmployeeMgmServiceImpl implements IEmployeeMgmService {
	@Autowired
	private IEmployeeRepository repo;

	@Override
	public List<EmployeeVO> showAllEmployee() {
		/*//use repo
		List<Employee> listemp=repo.findAll();
		//convert listemp to listvo
		List<EmployeeVO> listvo=new ArrayList();
		listemp.forEach(emp->{
			EmployeeVO vo=new EmployeeVO();
			BeanUtils.copyProperties(emp, vo);
			listvo.add(vo);
		});
		return listvo;
	}

}*/
List<Employee> emp=repo.findAll();
		
		List<EmployeeVO> listVO=new ArrayList();
		
		emp.forEach(entity->
		{
			EmployeeVO vo=new EmployeeVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});
		return listVO;
	}

}
