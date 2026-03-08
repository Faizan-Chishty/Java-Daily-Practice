package com.Arrays;

import java.util.Scanner;

//Q) Search the elements of an array
public class SearchElements {

	public static void main(String[] args) {
		int count = 0;
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Size Of the array :");
		int size = sc.nextInt();
		int arr[] = new int[size]; // Give the Size of the array

		System.out.println("Enter the Element of an array :");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt(); // Give the elements of array
		}
		System.out.println("Enter the searching element");
		int search = sc.nextInt(); // Enter the Searching elements
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == search) {
				count++;
			}
		}
		if (count > 0) {
			System.out.println("Item Found " + count + " times");

		} else {
			System.out.println("Not Found");
		}
		sc.close();
	}

}
