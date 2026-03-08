package com.AssignmentBasicJavaPrograms;

// Write a java program to convert meters into centi-meters and milli-meters

import java.util.Scanner;

public class CentimeterAndMilimeters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter meter value : ");
		int m = sc.nextInt();
		
		int centimeter= m*100;
		int millimeter=m*1000;
		
		System.out.println("Centimeter :"+centimeter);
		System.out.println("Millimeter :"+millimeter);
		
		
		sc.close();
		
		

	}

}
