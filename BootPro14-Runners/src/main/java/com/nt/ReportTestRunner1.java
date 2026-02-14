package com.nt;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
//import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;


@Component
//@Order(40)
public class ReportTestRunner1 implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		System.out.println("ReportTestRunner1.run() CammandLineRunner()");
		System.out.println("Commaned Args::"+Arrays.toString(args));
System.out.println("==========================");
	}

}
