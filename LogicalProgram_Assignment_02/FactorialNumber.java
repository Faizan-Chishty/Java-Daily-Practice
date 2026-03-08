package com.LogicalProgram_Assignment_02;

//The factorial of a number is the multiplication of all the numbers between 1 and the number itself.
//It is written like this: n!. So the factorial of 2 is 2! (= 1 × 2).

// ex 5 factorial is = 1*2*3*4*5 = 120

import java.util.Scanner;

public class FactorialNumber {

	public static void main(String[] args) {

		int fact=1;
		Scanner sc=new Scanner(System.in);
        
		System.out.println("Enter a number :");
		int num = sc.nextInt();
		
		for(int i=1;i<=num;i++) {
			
			fact=fact*i;
		}
		System.out.println("Factorial Of "+ num +" is : "+fact);
		// Close the scanner to prevent resource leaks
		
	sc.close();
	}

}
