package com.Arrays;

import java.util.Arrays;

//In Multidimensional Array data will store in matrix form which means in rows and column.
//Syntax : int arr[][]=new int[rows][columns];
public class MultiDimensionArray_01 {

	public static void main(String[] args) {
		
		int arr[][]=new int[2][2];
		arr[0][0]=100;
		arr[0][1]=200;
		arr[1][0]=300;
		arr[1][1]=400;
		
       for(int [] f:arr) {
    	   System.out.println(Arrays.toString(f));
       }
       System.out.println("====Another Way to ge-tting all elements in array=====");
       
       for(int i=0;i<arr.length;i++) {
    	   for(int j=0;j<arr.length;j++) {
    		   System.out.println(arr[i][j]);
    	   }
       }
	}

}
