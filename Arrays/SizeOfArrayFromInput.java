package com.Arrays;

import java.util.Arrays;
import java.util.Scanner;

//Q)Give a size and elements of array from input

public class SizeOfArrayFromInput {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Size Of the array :");
		      int sizeOfArray =sc.nextInt();
	    	 int[]arr=new int[sizeOfArray]; //we are taking size of array from input
	    	 
	    	 System.out.println("This size of array :"+arr.length);
		
		System.out.println("Enter the Elements of array ::");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();	
		}
		System.out.println("Array Elements :");
		for(int i=0;i<arr.length;i++) {
		Arrays.sort(arr);
	    System.out.println(arr[i]);	
		}
		sc.close();
	}
}
