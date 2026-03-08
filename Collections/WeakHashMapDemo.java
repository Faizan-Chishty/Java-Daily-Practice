package com.Collections;

import java.util.WeakHashMap;

// Importing necessary classes

// The WeakHashMapDemo class demonstrates the use of WeakHashMap in Java.

// WeakHashMap is a specialized implementation of the Map interface that uses weak references for keys.

// It is part of the java.util package and is used when you want to allow keys to be garbage collected when they are no longer in use.

// WeakHashMap is not synchronized, meaning it is not thread-safe.

// It is generally preferred when you need to manage a collection of key-value pairs where keys can be garbage collected.

// WeakHashMap is a part of the Java Collections Framework and was introduced in JDK 1.2.

// WeakHashMap is useful for implementing caches or mappings where you want to allow keys to be reclaimed by the garbage collector when they are no longer in use.



public class WeakHashMapDemo {
	
	public static void main(String[] args) {
		
		WeakHashMap<String, Integer> weakMap = new WeakHashMap<>();
		
		weakMap.put("One", 1);
		weakMap.put("Two", 2);
		weakMap.put("Three", 3);
		weakMap.put("Four", 4);
		weakMap.put("Five", 5);
		
		System.out.println("WeakHashMap before nullifying keys: " + weakMap);
		// Nullifying keys to allow them to be garbage collected
		weakMap.keySet().forEach(key -> {
			// This will not remove the keys, but will allow them to be garbage collected
			key = null;
		});
		System.gc(); // Suggesting garbage collection
		
		try {
			Thread.sleep(1000); // Sleep to allow garbage collection to occur
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("WeakHashMap after nullifying keys: " + weakMap);
		// Note: The output may vary depending on whether the garbage collector has run or not.
		// If the garbage collector has run, the keys may be removed from the WeakHashMap.
		// If the garbage collector has not run, the keys will still be present in the WeakHashMap.
		System.out.println("Size of WeakHashMap: " + weakMap.size());
		
	}

}
