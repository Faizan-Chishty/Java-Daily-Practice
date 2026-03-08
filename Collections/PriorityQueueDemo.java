package com.Collections;

// PriorityQueue is a part of the Java Collections Framework and implements the Queue interface.

// It is a collection that stores elements in a specific order, typically based on their natural ordering or a specified comparator.

// PriorityQueue allows for efficient insertion and removal of elements, making it suitable for scenarios where elements need to be processed based on their priority.

// PriorityQueue does not allow null elements, and it does not guarantee the order of elements when they have the same priority.

//	// PriorityQueue is not synchronized, meaning it is not thread-safe.

// PriorityQueue is generally preferred when you need to process elements based on their priority, such as in task scheduling or event handling.

// Common methods in PriorityQueue include offer(), poll(), peek(), and remove().

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {

	public static void main(String[] args) {

		Queue<String> pq = new PriorityQueue<>(); // Creating a PriorityQueue instance

		// Adding elements to the PriorityQueue

		pq.offer("Element 1"); // Using offer() to add an element, which returns false if the Queue is full
		pq.add("Element 2"); // Using add() to add an element, which throws an exception if the Queue is full
		pq.offer("Element 3");
		pq.add("Element 4");
		pq.offer("Element 5");
		System.out.println("PriorityQueue Elements: " + pq); // Displaying the elements in the PriorityQueue
		System.out.println("=======================================");
		
		System.out.println("Peek at head of PriorityQueue: " + pq.peek()); // Peeking at the head of the PriorityQueue
		System.out.println("=======================================");
		
		pq.poll(); // Removing the head of the PriorityQueue, which is "Element 1"
		System.out.println("After poll(): " + pq); // Displaying the elements after polling
		System.out.println("=======================================");
		
		pq.remove("Element 3"); // Removing a specific element from the PriorityQueue
		System.out.println("After remove('Element 3'): " + pq); // Displaying the elements after removing "Element 3"
		System.out.println("=======================================");
		
		System.out.println("PriorityQueue size: " + pq.size()); // Displaying the size of the PriorityQueue
		System.out.println("=======================================");
		
		System.out.println("Is PriorityQueue empty? " + pq.isEmpty()); // Check if the PriorityQueue is empty
		System.out.println("=======================================");
		
		System.out.println("Does PriorityQueue contain 'Element 2'? " + pq.contains("Element 2")); // Check if the
																									// PriorityQueue
																									// contains a
																									// specific element
	}

}
