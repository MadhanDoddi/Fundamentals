package com.codegnan.fundamentals;
import java.util.Scanner;
public class ATMExample {

	public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         double AccountBalance = 50000.0;
         System.out.println("enter withdrawl Amount: ");
         double withdrawlAmount = scanner.nextDouble();
         if(withdrawlAmount <= AccountBalance) {
        	 AccountBalance = withdrawlAmount;
        	 System.out.println("withdrawn Succesfully: "+withdrawlAmount+"remaining account balance :"+AccountBalance);
        	  }else {
        		  System.out.println("Insufficient funds");
        	  }
         scanner.close();
	}

}
