package com.AssignmentBasicJavaPrograms;

import java.util.Scanner;

public class BMI {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your weight :");
		double w = sc.nextDouble();

		System.out.println("Enter your height :");
		double h = sc.nextDouble();

		System.out.println("BMI :" + w / (h * h));

		sc.close();
	}

}
