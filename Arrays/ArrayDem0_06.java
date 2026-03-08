package com.Arrays;

public class ArrayDem0_06 {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		
	arr[0]=100; // it will update 0th index value 1 to 100;
	arr[1]=101; // it will update 1th index value 2 to 101;
		
	
		System.out.println(arr[0]);
		System.out.println(arr[1]);
System.out.println("=======================================");	
		System.out.println(arr[101]);//ArrayIndexOutOfBoundsException(101 index not available in array);

	}

}
