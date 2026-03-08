package com.Collections;

import java.util.Map;

// TreeMap is a part of the Java Collections Framework and implements the Map interface.

// It is a collection that stores key-value pairs, where each key is unique and maps to a specific value.

// TreeMap maintains the natural ordering of keys or a specified comparator, meaning the order of keys is sorted.

// TreeMap does not allow null keys, but it allows null values.

// TreeMap allows for efficient insertion, deletion, and lookup of elements.

// It is not synchronized, meaning it is not thread-safe.



public class TreeMapDemo {
	
	public static void main(String[] args) {
		
		
		Map<Integer, String> tm = new java.util.TreeMap<>(); // Creating a TreeMap instance
		
		// Adding key-value pairs to the TreeMap
		
		tm.put(5, "Five");
		tm.put(3, "Three");
		tm.put(8, "Eight");
		tm.put(1, "One");
		tm.put(4, "Four");
		tm.put(2, "Two");
		tm.put(7, "Seven");
		tm.put(6, "Six");
		tm.put(9, "Nine");
		tm.put(10, "Ten");
		tm.put(0, "Zero");
		tm.put(11, "Eleven");
		
		System.out.println("TreeMap Elements: " + tm);
	}

}
