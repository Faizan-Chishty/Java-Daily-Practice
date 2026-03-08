package com.Arrays;

public class ReverseArray {
	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.println(arr[i]);
		}

		System.out.println("=========================Another Way=======================");

		int temp = 0;

		for (int i = 0; i < arr.length / 2; i++) {
			temp = arr[i];
			arr[i] = arr[arr.length - 1 - i];
			arr[arr.length - 1 - i] = temp;
		}
		for (int n : arr) {
			System.out.println(n + " ");
		}

	}

}
