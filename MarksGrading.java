package com.codegnan.fundamentals;
import java.util.Scanner;
public class MarksGrading {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Student Marks");
		int Marks = scanner.nextInt();
		char Grade = Marks>=90? 'O': 
						Marks>=80? 'S' : 
							Marks >=70 ? 'A':
								Marks>=60? 'B' :
									Marks >=50? 'C': 
										Marks >=40? 'D': 'F';
		System.out.println("Student marks :"+Marks+"grade is: "+Grade);
		scanner.close();
	}

}
