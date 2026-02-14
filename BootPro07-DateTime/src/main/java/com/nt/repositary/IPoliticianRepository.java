package com.nt.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.Politican;

public interface IPoliticianRepository extends JpaRepository<Politican, Integer> {

}
