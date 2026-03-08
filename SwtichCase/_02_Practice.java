package com.SwtichCase;
import java.util.Scanner;

public class _02_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a num : ");
		int num=sc.nextInt();
	  switch(num) {
	    
	case 1: System.out.println("Faizan ");
		  break;     // break is optional 
		  
	case 202 : System.out.println(" Shoaib ");
		
	case 3: System.out.println("Azeem");
	
	case 4 : System.out.println("Aman");
	 break;
	
	 default: System.out.println("oops your entry not found");  // default case is optional
	
		}
	  sc.close();
		
	}

}
