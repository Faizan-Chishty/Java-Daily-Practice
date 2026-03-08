package com.Collections;
// LinkedHashMap is a part of the Java Collections Framework and implements the Map interface.

// It is a collection that stores key-value pairs, where each key is unique and maps to a specific value.

// LinkedHashMap maintains the insertion order of elements, meaning the order of keys is preserved as they were added.

// LinkedHashMap allows for null values and one null key, but it does not allow duplicate keys.

// LinkedHashMap allows for efficient insertion, deletion, and lookup of elements.

// It is not synchronized, meaning it is not thread-safe.

// LinkedHashMap is generally preferred when you need to store a collection of key-value pairs while maintaining the order of elements.

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {
	
	public static void main(String[] args) {
		
		
		Map<String, Integer> lhm = new LinkedHashMap<>(); // Creating a LinkedHashMap instance
		
		
		// Adding key-value pairs to the LinkedHashMap
		lhm.put("Faizan", 25);
		lhm.put("Java", 10);
		lhm.put("Collections", 15);
		lhm.put("Python", 20);
		lhm.put("JavaScript", 30);
		lhm.put("C++", 18);
		lhm.put("C#", 22);
		lhm.put("Ruby", 28);
		lhm.put("Go", 12);
		
		System.out.println("LinkedHashMap Elements: " + lhm);
	}

}
