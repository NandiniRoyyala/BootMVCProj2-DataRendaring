package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Purson;

public interface iperson extends JpaRepository<Purson,Integer>{
	

}
