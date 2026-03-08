package com.Oops;

// Multiply by method overloading
public class Overloading_01 {

	void multiply(int a, int b) {
		System.out.println("Multiplication :" + a * b);
	}

	void multiply(int a, int b, int c) {
		System.out.println("Multiplication :" + a * b * c);
	}

	public static void main(String[] args) {
		Overloading_01 ov1 = new Overloading_01();
		ov1.multiply(12, 23);
		ov1.multiply(121, 222, 38);

	}
}
