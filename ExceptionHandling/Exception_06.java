package com.ExceptionHandling;

public class Exception_06 {
	public static void main(String[] args) {
		try {
			int f;
			return;
		} catch (Exception e) {
			
			System.out.println("inCatchBlock");
		}
		finally {
			System.out.println("inFinallyBlock");
		}
	}
}
