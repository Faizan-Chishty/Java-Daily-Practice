package com.Collections;

import java.util.Vector;

// // Vector is a part of the Java Collections Framework and implements the List interface.
// // It is similar to ArrayList but is synchronized, making it thread-safe.
// // Vector allows for dynamic array resizing and can grow as needed.
// // It is generally preferred when thread safety is required, but it may have performance overhead due to synchronization.
// // Vector is less commonly used in modern Java applications compared to ArrayList.
// // Vector is legacy class in Java.
// // Vector is introduced in JDK 1.0 and is part of the Java Collections Framework.
// // Collections framework is introduced in JDK 1.2.

public class VectorDemo {

	public static void main(String[] args) {

		// Create a vector of Strings
		Vector<String> names = new Vector<>();

		// Add elements
		names.add("Faizan");
		names.add("Shoaib");
		names.add("Azeem");

		// Insert at index
		names.add(1, "Aman");

		// Get element
		System.out.println("Element at index 2: " + names.get(2));

		// Remove element
		names.remove("Azeem");

		// Iterate
		for (String name : names) {
			System.out.println(name);
		}
	}
}
