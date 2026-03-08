package com.LogicalProgram_Assignment_02;

import java.util.Scanner;

public class BrandName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your Brand Name :");
		String name=sc.next();
		
		if( name.equals("Nike")) {
			System.out.println("Just do it");
			 
		} 
		
		else if(name.equals("Puma")){
			System.out.println("Forever Faster");
		}
		
		else if(name.equals("Reebok")) {
			System.out.println("I am what I am");
			
		}
		else if(name.equals("Adidas")) {
			System.out.println("Impossible is Nothing ");
		}
		
	else {
			System.out.println("Oops Sorry....Brand Not Found :( ");
		}
	sc.close();
	}

}
