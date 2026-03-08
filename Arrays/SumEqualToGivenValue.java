 package com.Arrays;

//Q) Write a java program to find array element pairs whose sum is equal to given number .
// Input Array : {3,5,1,6,2,7,9}
// Input Number : 8
// Output : 3,5=8
//          1,7=8
//          6,2=8		

public class SumEqualToGivenValue {

	public static void main(String[] args) {
		
		int arr[]= {3,5,1,6,2,7,9};
		
		int sum=8;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==sum) {
					System.out.println(arr[i]+"+"+arr[j]+"="+sum);
					
				}
			}
		}
	

	}

}
