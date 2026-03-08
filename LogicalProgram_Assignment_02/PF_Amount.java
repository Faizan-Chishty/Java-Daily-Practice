package com.LogicalProgram_Assignment_02;

import java.util.Scanner;

public class PF_Amount {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc=new Scanner(System.in);
         
         System.out.println("Enter your Basic Salary : ");
         int salary = sc.nextInt();
         
         System.out.println("PF Amount :"+(salary/100)*12);
         sc.close();
	}

}
