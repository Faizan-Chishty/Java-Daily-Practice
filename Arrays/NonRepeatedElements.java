package com.Arrays;



//Q) Write a java program to find non-repeated elements in array
//input = {2,3,2,1,3,4,5}
//output = 1,4,5

public class NonRepeatedElements {

	public static void main(String[] args) {
		
		int arr[]= {2,3,2,1,3,4,5};
		
		for(int i=0;i<arr.length;i++) {
			int count=0;
			for(int j=0;j<arr.length;j++) {
				
				if(arr[i]==arr[j]) {
						count++;
				}
			}	
	 		  if(count==1) {
 	     	System.out.println(arr[i]);
			}
		}
	}
}


