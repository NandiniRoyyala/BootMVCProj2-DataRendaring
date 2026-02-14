package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Employee;

public interface IPoersonRepo extends JpaRepository<Employee,Integer> {

}
