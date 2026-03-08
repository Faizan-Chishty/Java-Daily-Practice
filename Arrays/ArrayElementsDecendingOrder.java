package com.Arrays;

import java.util.Arrays;

public class ArrayElementsDecendingOrder {

	public static void main(String[] args) {
		int[]arr= {1,2,3,4,5,6,7,8,9};
		
		//Arrays.sort(arr);
	
		for(int i=arr.length-1;i>=0;i--) {
			System.out.println(arr[i]);
			 
		}
		System.out.println("=============Another Way============");
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
                  
				if(arr[j]>arr[i]){
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				
			}
		}

	}
		System.out.println(Arrays.toString(arr));
} 
}
