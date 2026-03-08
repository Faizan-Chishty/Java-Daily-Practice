package com.Collections;

import java.util.Iterator;
import java.util.TreeSet;

// TreeSet is a part of the Java Collections Framework and implements the Set interface.  

// It is a collection that does not allow duplicate elements and maintains a sorted order of the elements.

// TreeSet allows for efficient insertion, deletion, and lookup of elements.

// It is not synchronized, meaning it is not thread-safe.

// TreeSet is generally preferred when you need to store a unique set of elements while maintaining a sorted order.  

// TreeSet is implemented using a Red-Black tree, which provides logarithmic time performance for basic operations like add, remove, and contains.

// Default initial capacity of TreeSet is 16 and load factor is 0.75.

// TreeSet does not allow null elements, as it needs to compare the elements to maintain the sorted order.

// TreeSet insertion order is not guaranteed, but the elements will be sorted according to their natural ordering or by a specified comparator.

// Tree Set is available from Java 1.2 onwards.

// TreeSet is useful when you need to maintain a sorted set of elements while ensuring uniqueness.

// TreeSet provides methods like first(), last(), lower(), higher(), pollFirst(), and pollLast() to access elements in a sorted manner.

// TreeSet also provides methods like subSet(), headSet(), and tailSet() to create views of the set based on a range of elements..

// TreeSet can only impelemtent homogeneous data types, meaning all elements must be of the same type or implement the Comparable interface.

public class TreeSetDemo {
	public static void main(String[] args) throws Exception {

		TreeSet ts = new TreeSet();
		// Adding elements to the TreeSet
		ts.add("Faizan");
		ts.add("Java");
		ts.add("Collections");
		ts.add("Python");
		ts.add("DSA");
		ts.add("Algorithms");
		// ts.add(null); // Uncommenting this line will throw NullPointerException as
		// TreeSet does not allow null elements
		ts.add("C++");
		ts.add("Java"); // Duplicate element, will not be added
		ts.add("JavaScript");
		ts.add("Ruby");
		// ts.add(101); // Adding an integer element, TreeSet can hold heterogeneous
		// data types if they are comparable

		Iterator iterator = ts.iterator();
		System.out.println("TreeSet Elements:");
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		System.out.println("======================================");
		System.out.println("Is TreeSet empty? " + ts.isEmpty()); // Check if the TreeSet is empty
		System.out.println("======================================");
		System.out.println("Size of TreeSet: " + ts.size()); // Get the size of the TreeSet
		System.out.println("======================================");
		ts.remove("Python"); // Remove an element from the TreeSet
		System.out.println("After removing Python: " + ts);
		System.out.println("=======================================");
		System.out.println("Does TreeSet contain 'Java'? " + ts.contains("Java")); // Check if the TreeSet contains an
																					// element
		System.out.println("=======================================");
		System.out.println("First element in TreeSet: " + ts.first()); // Get the first element in the TreeSet
		System.out.println("=======================================");
		System.out.println("Last element in TreeSet: " + ts.last()); // Get the last element in the TreeSet
		System.out.println("=======================================");
		System.out.println("Lower than 'Java': " + ts.lower("Java")); // Get the element lower than 'Java'
		System.out.println("========================================");
		System.out.println("Higher than 'C++': " + ts.higher("C++")); // Get the element higher than 'C++'
		System.out.println("========================================");
		System.out.println("Higher than 'Java': " + ts.higher("Java")); // Get the element higher than 'Java'
		System.out.println("========================================");
		System.out.println("Poll first element: " + ts.pollFirst()); // Remove and return the first element
		System.out.println("========================================");
		// Polling removes the first element and returns it, or returns null if the set
		// is empty
		System.out.println("After polling first element: " + ts);
		System.out.println("========================================");
		System.out.println("Poll last element: " + ts.pollLast()); // Remove and return the last element
		// Polling removes the last element and returns it, or returns null if the set
		// is empty
		System.out.println("========================================");
		System.out.println("After polling last element: " + ts);
		System.out.println("=======================================");
		System.out.println("SubSet from 'C++' to 'JavaScript': " + ts.subSet("C++", "JavaScript")); // Get a subset of
																									// the TreeSet
		System.out.println("=======================================");
		System.out.println("HeadSet up to 'Java': " + ts.headSet("Java")); // Get a head set of the TreeSet
		System.out.println("=======================================");
		System.out.println("TailSet from 'Java': " + ts.tailSet("Java")); // Get a tail set of the TreeSet
		System.out.println("=======================================");
		System.out.println("TreeSet Elements after all operations: " + ts); // Display the TreeSet elements after all
																			// operations

	}

}
