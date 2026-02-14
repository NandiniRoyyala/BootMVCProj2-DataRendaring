package com.nt.runners;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.Politican;
import com.nt.service.IPoliticianMgmtService;


@Component
public class DateTimeTestRunner implements CommandLineRunner {
	
	@Autowired
	private IPoliticianMgmtService service;
	

	@Override
	public void run(String... args) throws Exception {
    try {
	   Politican politician=new Politican("modi",true,"gujarat");
	   politician.setDob(LocalDate.of(1950,12,13));
	   politician.setTob(LocalTime.of(10, 20, 10));
	   politician.setDoj(LocalDateTime.of(1980,10,10,10,20,10));
	   String msg=service.registerPolitician(politician);
	   System.out.println(msg);
	
   }
   catch(Exception e) {
	   e.printStackTrace();
   }

	}

}
