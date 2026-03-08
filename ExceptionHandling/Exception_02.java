package com.ExceptionHandling;

import java.io.FileReader;

public class Exception_02 {
	public static void main(String[] args) {
		try (FileReader fr = new FileReader("abc.txt")) {

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
