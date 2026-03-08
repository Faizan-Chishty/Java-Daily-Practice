package com.Collections;

import java.util.LinkedHashSet;

// LinkedHashSet is a part of the Java Collections Framework and implements the Set interface.
// It is a collection that does not allow duplicate elements and maintains a linked list of the elements in the order they were added.
// LinkedHashSet allows for efficient insertion, deletion, and lookup of elements.
// It is not synchronized, meaning it is not thread-safe.
// LinkedHashSet is generally preferred when you need to store a unique set of elements while maintaining the insertion order.
// LinkedHashSet is implemented using a hash table and a linked list, which provides constant time performance for basic operations like add, remove, and contains.
// Default initial capacity of LinkedHashSet is 16 and load factor is 0.75. cause it is a subclass of HashSet.
// LinkedHashSet allows one null element, but it does not allow duplicate null elements.
// LinkedHashSet insertion order is guaranteed, meaning the order of elements will be the same as the order they were added.
// It is useful when you need to maintain the order of elements while ensuring uniqueness.
// It is available from Java 1.4 onwards.

public class LinkedHashSetDemo {
	public static void main(String[] args) {

		LinkedHashSet<String> lhs = new LinkedHashSet<>();

		// Adding elements to the LinkedHashSet
		lhs.add("Faizan");
		lhs.add("Java");
		lhs.add("Collections");
		lhs.add("Faizan"); // Duplicate element, will not be added
		lhs.add("Python");
		lhs.add("Java"); // Duplicate element, will not be added
		lhs.add("DSA");
		lhs.add(null); // Adding null element
		lhs.add("Algorithms");
		lhs.add(null); // Adding another null element, will not be added again (LinkedHashSet allows
						// only one null element)
		
	   

		System.err.println("LinkedHashSet Elements :" + lhs);

		System.out.println("======================================");

		System.out.println("Is LinkedHashSet empty? " + lhs.isEmpty()); // Check if the LinkedHashSet is empty
		System.out.println("======================================");
		System.out.println("Size of LinkedHashSet: " + lhs.size()); // Get the size of the LinkedHashSet
		System.out.println("======================================");
		lhs.remove("Python"); // Remove an element from the LinkedHashSet
		System.out.println("After removing Python: " + lhs);
		System.out.println("=======================================");

		System.out.println("Does LinkedHashSet contain 'Java'? " + lhs.contains("Java")); // Check if the LinkedHashSet
																							// contains an element
		System.out.println("=======================================");
	}

}
