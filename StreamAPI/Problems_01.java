package com.StreamAPI;

import java.util.Arrays;
import java.util.List;

// Write a java program to print length of the names which starts with character "A" using Stream API.

public class Problems_01 {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Ethan", "Fiona", "George", "Hannah",
				"Ian", "Jack");

		names.stream().filter(name -> name.startsWith("A")) // Filter names that start with "A"
				.mapToInt(String::length) // Map to their lengths
				.forEach(length -> System.out.println(length)); // Print each length

	}

}
