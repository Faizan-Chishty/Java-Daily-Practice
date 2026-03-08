package com.AssignmentBasicJavaPrograms;

import java.util.Scanner;

public class SwapTwoNumWithoutUsingThirdVar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        
        System.out.println(" Enter a value");
             int a = sc.nextInt();
             
             System.out.println("Enter b vlaue");
             int b = sc.nextInt();
             a=a+b; // a=30 ; a=30+20=50 now a=50
             b=a-b; // b=20;  b=50-20=30 now b=30
             a=a-b; //        a =50-30=20 now a became 20
             System.out.println("a :"+a);
             System.out.println("b :"+b);
             
             sc.close();
	}

}
