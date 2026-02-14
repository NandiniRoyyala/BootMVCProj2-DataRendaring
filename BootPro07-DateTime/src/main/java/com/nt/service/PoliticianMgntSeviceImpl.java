package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Politican;
import com.nt.repositary.IPoliticianRepository;

@Service
public class PoliticianMgntSeviceImpl implements IPoliticianMgmtService {
	@Autowired
	private IPoliticianRepository  politicianRepo;

	@Override
	public String registerPolitician(Politican politican) {
	  int idval=politicianRepo.save(politican).getPid();
		return "Politician is registered with the id value ::"+idval;
	}

	
	
	
	
	@Override
	public Politican showPoliticianById(int id) {
	
		return politicianRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid id"));
		
	}

	@Override
	public Iterable<Politican> showAllPolitican() {
	
		return politicianRepo.findAll();
	}


	
}
