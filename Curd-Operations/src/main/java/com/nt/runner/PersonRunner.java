package com.nt.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Purson;
import com.nt.service.Ipersonservice;

@Component

public class PersonRunner implements CommandLineRunner {
@Autowired

private Ipersonservice service;
	@Override
	public void run(String... args) throws Exception {
		
		
		Purson p=new Purson();
	    p.setId(101);
		p.setName("nandini");
	    p.setAddrs("mulapadu");
	    p.setCollege("deeksha");
	
	    String s=service.insertData(p);
	    System.out.println(s);
	    System.out.println(p);
	    
	    long l=service.getPursonCount();
	    System.out.println(l);
		
		
		
		
	}

}
