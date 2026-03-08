package com.Arrays;

import java.util.Scanner;

//Q) Write a java program to calculate sum of array

public class SumOfArray {
	public static void main(String[] args) {
		
		int arr[]=new int[5]; int sum=0;
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter Elements in array : ");
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {

		      sum = arr[i]+sum;
		}
		System.out.println("Addition :"+sum);
		sc.close();
	}

}
