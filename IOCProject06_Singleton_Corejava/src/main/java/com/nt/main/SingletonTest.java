package com.nt.main;

import com.nt.test.Printer;

public class SingletonTest {

	public static void main(String args[]) {
		System.out.println("Execution start from Main");

		// getInstance
		Printer printer1 = Printer.getInstance();
		Printer printer2 = Printer.getInstance();

		System.out.println(printer1.hashCode() + "  " + printer2.hashCode());
		System.out.println("---------------");
		System.out.println("printer1==printer2?" + (printer1 == printer2));

		printer1.printlnDate("hii");
		printer2.printlnDate("hello");

	}

}
