package com.Arrays;

import java.util.Scanner;

//Q) Delete an element in array ;
public class DeleteElement {

	public static void main(String[] args) {
		int count=0;
		Scanner sc=new Scanner(System.in);
        
		System.out.println("Enter a Array Size : ");
		int size=sc.nextInt();
		int arr[]=new int[size];
		
		System.out.println("Enter the Elements in array :");
		for(int i=0;i<arr.length;i++) {
		   arr[i]=sc.nextInt();
		}
		System.out.println("Enter the Delete Element : ");
		int delete=sc.nextInt();

		for(int i=0;i<arr.length;i++){
			if(arr[i]==delete) {
				
				for(int j=i;j<arr.length-1;j++) {
					arr[j]=arr[j+1];
				}
				 count++;
				 	}
	        }
		
			if(count==0) 
			{
			  System.out.println("Oopsss...Elements Cannot be Found");
				}
			else 
			  {
				System.out.println("Elements Deleted Successfully :");
				System.out.println("After Deletion Elements are :");
				   for(int k=0;k<arr.length-1;k++)
				       {
						System.out.println(arr[k]);
						}
				   }
			sc.close();
			}
	}


