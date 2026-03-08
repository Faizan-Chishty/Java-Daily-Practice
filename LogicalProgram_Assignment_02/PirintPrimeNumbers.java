package com.LogicalProgram_Assignment_02;
 
//Their are so many types of number :-
// 
//Prime number :- The number is only divisible by 1 and itself.
//  Ex : 2,3,5,7,9,11,13,17,...so on
//  
//Natural Number :- 1,2,3,4,5,6,7...so on
//
//Whole Number :- 0,1,2,3,4,5,6,7,...so on
//
//Even Number :- The number is divided by 2  
//  Ex : 2,4,6,8,10,12,14,16,18,20,22,24,26,28,30....
//
//Odd Number :- The Number Cannot be divided by 2 
//  Ex : 1,5,7,9,11,13,15,17,19,21,23,25,27,29....


public class PirintPrimeNumbers {

	public static void main(String[] args){
		
		for(int i=2;i<=100;i++) {
		  for(int j=2;j<=i;j++) {
			  if(i%2!=0) {
				  System.out.println(i);
				  
			  }
			  break; // break is used to exit the loop
			}
		  
		}
		
		
		

	}

}
