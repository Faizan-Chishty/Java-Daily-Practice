package com.AssignmentBasicJavaPrograms;

import java.util.Scanner;

// Write a age caculation program based on birth year .

public class Age_Calculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		
		System.out.print("Enter your birth year : ");
		int year=sc.nextInt();
		int Youryear=2024-year;
		 System.out.println(Youryear);
		 
         sc.close();
	}

}
