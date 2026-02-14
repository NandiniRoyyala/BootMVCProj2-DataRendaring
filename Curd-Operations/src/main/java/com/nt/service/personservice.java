package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.css.Rect;

import com.nt.entity.Purson;
import com.nt.repo.iperson;
@Service
public class personservice implements Ipersonservice {
@Autowired
private  iperson personservice;
	@Override
	public String insertData(Purson purson) {

		Purson ps=personservice.save(purson);
		
		personservice.save(purson);
		return "datais inserted";
	}
	
	
	@Override
	public long getPursonCount() {
		
		return personservice.count();
	}

}
            