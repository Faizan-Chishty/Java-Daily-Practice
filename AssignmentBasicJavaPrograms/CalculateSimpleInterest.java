package com.AssignmentBasicJavaPrograms;

import java.util.Scanner;

public class CalculateSimpleInterest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Your PrincipalAmount : ");
		int p = sc.nextInt();
		
		System.out.println("Enter Your TimePeriod : ");
		int t = sc.nextInt();
		
		System.out.println("Enter Your RateOfInterest : ");
          int r = sc.nextInt();
          
          int SimpleInterest=(p*t*r)/100;
          System.out.println("SimpleInterest :"+ SimpleInterest);

          sc.close();
	}

}
