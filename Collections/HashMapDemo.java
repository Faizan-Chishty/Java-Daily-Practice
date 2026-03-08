package com.Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

// HashMap is a part of the Java Collections Framework and implements the Map interface.

// It is a collection that stores key-value pairs, where each key is unique and maps to a specific value.

// HashMap does not guarantee the order of elements, meaning the order of keys may change when new elements are added or removed.

// HashMap allows for null values and one null key, but it does not allow duplicate keys.

// HashMap allows for efficient insertion, deletion, and lookup of elements.

// It is not synchronized, meaning it is not thread-safe.

// HashMap is generally preferred when you need to store a collection of key-value pairs without caring about the order of elements.

// HashMap is implemented using a hash table, which provides constant time performance for basic operations like put, get, and remove.

// Default initial capacity of HashMap is 16 and load factor is 0.75.

public class HashMapDemo {
	public static void main(String[] args) {

		Map<String, String> hsm = new HashMap<>(); // Creating a HashMap instance
		// Adding key-value pairs to the HashMap
		hsm.put("Faizan", "Java Developer");
		hsm.put("Java", "Programming Language");
		hsm.put("Collections", "Java Collections Framework");
		hsm.put("Python", "Programming Language");

		System.out.println("HashMap Elements: " + hsm);

		System.out.println("======================================");
		System.out.println("Is HashMap empty? " + hsm.isEmpty()); // Check if the HashMap is empty
		System.out.println("======================================");

		System.out.println("Size of HashMap: " + hsm.size()); // Get the size of the HashMap
		System.out.println("======================================");

		hsm.remove("Python"); // Remove an element from the HashMap
		System.out.println("After removing Python: " + hsm);
		System.out.println("=======================================");

		System.out.println("Does HashMap contain key 'Java'? " + hsm.containsKey("Java")); // Check if the HashMap
																							// contains a key
		System.out.println("=======================================");
		System.out.println(
				"Does HashMap contain value 'Programming Language'? " + hsm.containsValue("Programming Language")); // Check
																													// if
		System.out.println("=================================="); // the
		// HashMap
		Set keySet = hsm.keySet();
		System.out.println("Keys in HashMap: " + keySet); // Get the set of keys in the HashMap
															// contains
															// a
															// value
		System.out.println("=======================================");

		/// Below are Interview Questions on HashMap for iterator and entrySet
		Set<Entry<String, String>> entrySet = hsm.entrySet();
		Iterator<Entry<String, String>> iterator = entrySet.iterator();
		while (iterator.hasNext()) {
			Entry<String, String> entry = iterator.next();
			System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue()); // Iterate through the
																							// HashMap entries

		}

		System.out.println("=======================================");
		System.out.println("Value for key 'Faizan': " + hsm.get("Faizan")); // Get the value for a specific key
		System.out.println("=======================================");
		System.out.println("Keys in HashMap: " + hsm.keySet()); // Get the set of keys in the HashMap
		System.out.println("=======================================");
		System.out.println("Values in HashMap: " + hsm.values()); // Get the collection of values in the HashMap
		System.out.println("=======================================");
		System.out.println("HashMap Elements after clearing: " + hsm);
		hsm.clear(); // Clear the HashMap
		System.out.println("After clearing HashMap: " + hsm); // Display the HashMap after clearing
		System.out.println("=======================================");
		System.out.println("Is HashMap empty after clearing? " + hsm.isEmpty()); // Check if the HashMap is empty after
																					// clearing
		System.out.println("=======================================");
		System.out.println("Size of HashMap after clearing: " + hsm.size()); // Get the size of the HashMap after
																				// clearing
		System.out.println("=======================================");
		System.out.println("HashMap Elements after clearing: " + hsm); // Display the HashMap after clearing
		System.out.println("=======================================");

	}
}
