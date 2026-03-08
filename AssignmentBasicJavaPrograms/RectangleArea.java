package com.AssignmentBasicJavaPrograms;

import java.util.Scanner;

public class RectangleArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter Length : ");
		int l = sc.nextInt();
		
		System.out.println("Enter width :");
		int b = sc.nextInt();
		
		int Area=l*b;
		
		System.out.println("Rectangle Area : "+Area);
		
		
		sc.close();
		
		

	}

}
