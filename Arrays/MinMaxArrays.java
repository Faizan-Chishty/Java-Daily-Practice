package com.Arrays;

import java.util.Arrays;

// Q. Find the Minimum and Maximum element of array

public class MinMaxArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		int[]arr= {323,3,565,78,90,45,1,323,44,40};
		
		Arrays.sort(arr);
		
		System.out.println("Max :"+arr[0]);
		System.out.println("Min :"+arr[arr.length -1]);
		
		System.out.println("======================Another Way to find and max and min=================");
		
		int max=arr[0];
		int min= arr[0];
		
		for(int i=0;i<arr.length;i++ ) {//interview recommended
			if(max>arr[i]) {
				max=arr[i];
			}
			if(min<arr[i]) {
				min=arr[i];
			}
			
		}
		System.out.println("Max Element :"+max);
		System.out.println("Min Elemnet :"+min);
	}

}
