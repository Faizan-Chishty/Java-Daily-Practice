package com.Arrays;

import java.util.Arrays;

public class SortingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[]arr= {12 , 55 , 32 , 6 , 8 , 1 , 45, 565 , 675};
		 
		//System.out.print("Array Before Sorting :: ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		Arrays.sort(arr);
        System.out.print("Array After Sorting :: ");
		
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}

}
