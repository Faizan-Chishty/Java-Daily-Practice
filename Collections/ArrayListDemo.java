package com.Collections;

import java.util.ArrayList;
import java.util.List;

//  This is a simple class definition in Java 	
//  collections are used to store and manipulate groups of objects.
// Collections framework provides a set of classes and interfaces for working with collections.
//  Collctions is a interface that defines a group of objects.
// Collection super (parent) interface is iterater.
//  Collection is a root interface in the collection hierarchy.
//  java.util package provides a set of classes and interfaces for working with collections.
// Collection is parent interface for List, Set, and Queue interfaces.
// List is an ordered collection that allows duplicate elements.
// List interface is implemented by ArrayList, LinkedList, and Vector classes.

public class ArrayListDemo {
	public static void main(String[] args) {
		// ArraayList class implements List interface
		// There are so many methods in ArrayList class
		// List l = new ArrayList();
		List l = new ArrayList();
		l.add("Hello");
		l.add("World");
		l.add(100);
		l.add(200.5);
		l.add(true);
		l.add('A');
		l.add(null); // Adding null element
		l.add("Hello"); // Adding duplicate element
		l.add(100); // Adding duplicate element
		System.out.println(l);

		System.out.println("==========================");

		l.clear();// Clear the list
		System.out.println(l);

		System.out.println("==========================");
		// Adding elements again after clearing the list
		l.add("Java");
		l.add("Collections");
		l.add(300);
		l.add(400.75);
		l.add(false);
		l.add('B');
		l.add(null); // Adding null element
		l.add("Java"); // Adding duplicate element

		l.add(0, "Faizan");// Insert element at index 0 but arraylist inserting elements are worst case
							// O(n) time complexity
		System.out.println(l);

		System.out.println("==========================");

		l.get(0); // Get element at index 0
		System.out.println("Element at index 0: " + l.get(0));

		System.out.println("==========================");
		l.remove(0); // Remove element at index 0
		System.out.println("After removing element at index 0: " + l);
		System.out.println("==========================");

		// Retrieving elements using for-each loop
		System.out.println("Retrieving elements using for-each loop:");
		for (Object obj : l) {
			System.out.println(obj);
		}
		System.out.println("==========================");
		// Retrieving elements using for loop
		System.out.println("Retrieving elements using for loop:");
		for (int i = 0; i < l.size(); i++) {
			System.out.println("Element at index " + i + ": " + l.get(i));
		}
		System.out.println("==========================");
		// Retrieving elements using iterator
		System.out.println("Retrieving elements using iterator:");
		java.util.Iterator it = l.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("==========================");
		// Retrieving elements using ListIterator
		System.out.println("Retrieving elements using ListIterator:");
		java.util.ListIterator lit = l.listIterator();
		while (lit.hasNext()) {
			System.out.println(lit.next());
		}
		System.out.println("==========================");
		// Retrieving elements using Streams
		System.out.println("Retrieving elements using Streams:");
		l.stream().forEach(System.out::println);
		System.out.println("==========================");
		// Checking if the list contains an element
		System.out.println("Does the list contain 'Java'? " + l.contains("Java"));
		System.out.println("Does the list contain 300? " + l.contains(300));
		System.out.println("Does the list contain 'Python'? " + l.contains("Python"));
		System.out.println("==========================");
		// Checking the size of the list
		System.out.println("Size of the list: " + l.size());
		System.out.println("==========================");
		// Checking if the list is empty
		System.out.println("Is the list empty? " + l.isEmpty());
		System.out.println("==========================");
		/// Note // ArrayList is not synchronized, so it is not thread-safe.
		/// ArrayList best use case for retrieving elements quickly.

	}

}
