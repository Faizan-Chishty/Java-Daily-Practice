package com.AssignmentBasicJavaPrograms;

// Write java program to print riminder and quotient between two number
import java.util.Scanner;



public class ReminderQuotient {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println(" Enter dividend : ");
		int dividend = sc.nextInt();
		
		System.out.println("Enter divisor : ");
		int divisor = sc.nextInt();
		 
		int Quotient=  dividend / divisor;
		int Reminder= dividend % divisor;
		
		System.out.println("Quotient :"+Quotient);
		System.out.println("Remnder :"+Reminder);
		
		sc.close();
	}

}
