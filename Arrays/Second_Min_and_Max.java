package com.Arrays;

import java.util.Arrays;

// Q) Write a java prgram to find second min and second max elements
public class Second_Min_and_Max {

	public static void main(String[] args) {
		
		int arr[]= {1001,3102,10,3,104,105};

		
		Arrays.sort(arr);
		
		System.out.println(arr[1]);
		System.out.println(arr[arr.length-2]);
		
		

		
	}

}
