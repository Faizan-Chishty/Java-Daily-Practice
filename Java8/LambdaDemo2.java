package com.Java8;

import java.util.Arrays;
import java.util.List;

public class LambdaDemo2 {
	public static void main(String[] args) {

		List<String> names = Arrays.asList("Faizan", "Shoaib", "Aamer", "Ali" , "ZindagiJhand");

		// Using lambda expression to print each element in the list
		names.sort((name1, name2) -> name1.compareTo(name2));

		System.out.println("Sorted Names: " + names);
	}

}
