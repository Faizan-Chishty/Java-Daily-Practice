package com.ExceptionHandling;

public class Exception_05 {
	public static void main(String[] args) {
		// Exception Handling in Java
		try {
			System.out.println(1);
			int i = 10 / 0;
			System.out.println(2);
		} catch (ArithmeticException e) {
			System.out.println(3);
			System.out.println("Error Msg :" + e.getMessage());
			System.out.println(4);
		}
		System.out.println(5);

	}
}
