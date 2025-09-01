package com.codegnan.fundamentals;

import java.util.Scanner;

public class IncomeTax {

	public static void main(String[] args) {
		Scanner scanner = new Scanner (System.in);
		System.out.println("enter the salary");
		double salary= scanner.nextDouble();
		double tax = (salary<=300000)?salary*0.05:
			(salary<=100000)?salary*0.10:salary*0.15;
	     tax=(salary>200000)?tax*0.89:tax;
	    System.out.println("Total tax to pay: "+tax);
	    scanner.close();

	}

}
