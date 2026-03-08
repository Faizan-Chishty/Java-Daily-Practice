package com.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class SlicingOperationDemo {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Faizan", "Chishty", "Sarwar", "UmarFaroque", "MaulaAli", "Faizan",
				"Chishty");

		names.stream().limit(3).forEach(n -> System.out.println(n)); // getting only 3 values form staring postion

		System.out.println("======================");

		names.stream().distinct().forEach(n -> System.out.println(n)); // getting unique values ignore duplicate values

		System.out.println("=======================");

		names.stream().skip(5).forEach(n -> System.out.println(n)); // skipping 5 values from strating position and
																	// printing reamining values

	}

}
