package com.LogicalProgram_Assignment_02;

import java.util.Scanner;

public class MarriageEligibility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a person Salary :");
		double salary = sc.nextDouble();
		
		System.out.println("Enter a person age");
		double age = sc.nextDouble();
		
		if(age<30 && salary>10000) {
			System.out.println("Eligible for marriage :)");
		}
		else {
			System.out.println("Sorry..Work Hard ");
		}
		
sc.close();
	}

}
