package com.Collections;

import java.util.IdentityHashMap;

// Importing necessary classes

// The IdentityHashMapDemo class demonstrates the use of IdentityHashMap in Java.

// IdentityHashMap is a specialized implementation of the Map interface that uses reference equality for keys.

// It is part of the java.util package and is used when reference equality is required instead of object equality.

// IdentityHashMap is not synchronized, meaning it is not thread-safe.

// It is generally preferred when you need to manage a collection of key-value pairs where keys are compared by reference.

// IdentityHashMap is a part of the Java Collections Framework and was introduced in JDK 1.2.



public class IdentityHashMapDemo {
	public static void main(String[] args) {
		
		IdentityHashMap<String, Integer> map = new IdentityHashMap<>();
		
		map.put("A", 1);
		map.put("B", 2);
		map.put("C", 3);
		map.put(new String("A"), 4); // This will not override the value for key "A" because it uses reference equality
		map.put(new String("B"), 5); // This will not override the value for key "B" because it uses reference equality
		map.put(new String("C"), 6); // This will not override the value for key "C" because it uses reference equality
		map.put("D", 7);
		map.put("E", 8);
		map.put("F", 9);
		
		// Iterating through the IdentityHashMap
		for (String key : map.keySet()) {
			System.out.println("Key: " + key + ", Value: " + map.get(key));
		}
		
	}

}
