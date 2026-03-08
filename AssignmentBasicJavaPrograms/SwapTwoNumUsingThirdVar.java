package com.AssignmentBasicJavaPrograms;

import java.util.Scanner;

public class SwapTwoNumUsingThirdVar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);

		System.out.println("Enter a value: ");
		 int a =sc.nextInt();
		 
		 System.out.println(" Enter  b value :");
		 
            int b= sc.nextInt();
            
              int  t;
            
            t=a;
            a=b;
            b=t;
            System.out.println("a :"+a+" b :"+b);
   System.out.println("===========================================");
   
   
   int x=10;
   int y= 20;
   
   int z;
   z=x;
   x=y;
   y=z;
   
   System.out.println("x :"+x);
   System.out.println("y :"+y);
   
   sc.close();
	}
}