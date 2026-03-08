package com.Arrays;

public class ArrayDemo_04 {

	public static void main(String[] args) {
		
		boolean arr[]= new boolean[3];
	//arr[0] will print boolean defalut value i.e:false
	//arr[1] will also print default value;	
		arr[2]=true;
		
    for( int i=0;i<arr.length;i++) {
    	System.out.println(arr[i]);
    	
    	
    	
    	// o/p 
    	
    	  //false
    	//false
    	//true
    }
		

	}

}
