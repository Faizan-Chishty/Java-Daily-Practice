package com.Collections;

import java.util.HashSet;
import java.util.Set;

// HashSet is a part of the Java Collections Framework and implements the Set interface.
// It is a collection that does not allow duplicate elements and does not guarantee the order of elements.
// HashSet allows for efficient insertion, deletion, and lookup of elements.
// It is not synchronized, meaning it is not thread-safe.
// HashSet is generally preferred when you need to store a unique set of elements without caring about their order.
// HashSet is implemented using a hash table, which provides constant time performance for basic operations like add, remove, and contains.
// Default initial capacity of HashSet is 16 and load factor is 0.75.
// HashSet allows one null element, but it does not allow duplicate null elements.
// HashSet insertion order is not guaranteed, meaning the order of elements may change when new elements are added or removed...
// Constructors of HashSet:
// 1. HashSet(): Creates an empty HashSet with the default initial capacity (16) and load factor (0.75).
// 2. HashSet(int initialCapacity): Creates an empty HashSet with the specified initial capacity and the default load factor (0.75).
// 3. HashSet(int initialCapacity, float loadFactor): Creates an empty HashSet with the specified initial capacity and load factor.

public class HashSetDemo {

	public static void main(String[] args) {

		Set<String> hashset = new HashSet<>();

		// Adding elements to the HashSet

		hashset.add("Faizan");
		hashset.add("Java");
		hashset.add("Collections");
		hashset.add("Faizan"); // Duplicate element, will not be added
		hashset.add("Python");
		hashset.add("Java"); // Duplicate element, will not be added
		hashset.add("DSA");
		hashset.add(null); // Adding null element
		hashset.add("Algorithms");
		hashset.add(null); // Adding another null element, will not be added again (HashSet allows only one
							// null element)

		hashset.isEmpty(); // Check if the HashSet is empty
		hashset.size(); // Get the size of the HashSet
		hashset.remove("Python"); // Remove an element from the HashSet
		hashset.contains("Java"); // Check if the HashSet contains an element
		// hashset.clear(); // Clear the HashSet
		// Iterate through the HashSet using for-each loop
		for (String element : hashset) {
			System.out.println(element);
		}
		// Display the HashSet elements
		// Note: The order of elements in HashSet is not guaranteed
		System.out.println("Size of HashSet: " + hashset.size());
	

	}

}
