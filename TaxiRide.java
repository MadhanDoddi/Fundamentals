package com.codegnan.fundamentals;
import java.util.Scanner;

public class TaxiRide {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the Distance Travelled");
		double distance= scanner.nextDouble();
		
		double fare= (distance<=2)?50:(distance<=10)?(50+(distance-2)*15):
						(50+(8*15)+(distance-10)*10);
		
				fare = (distance>20)?0.95*(50+8*15+10*10+(distance-20)*10):fare;
				System.out.println("total fare: "+fare);
				scanner.close();
	}

}
