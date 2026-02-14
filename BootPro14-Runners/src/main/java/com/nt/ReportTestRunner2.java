package com.nt;

import java.util.Arrays;
import java.util.Set;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
//import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;


@Component
//@Order(10)
public class ReportTestRunner2 implements ApplicationRunner {

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		System.out.println("ReportTestRunner2.run() Applocation Runner");
		System.out.println("NonOption Args"+args.getNonOptionArgs());
		System.out.println("Option Args are::");
		Set<String>names=args.getOptionNames();
		
		for(String name:names) {
			System.out.println(name+"-----"+args.getOptionValues(name));

	}

	System.out.println("==================");
	}

}
