package com.Collections;

import java.util.Iterator;
import java.util.Queue;

// Queue is a part of the Java Collections Framework and implements the Collection interface.

// It is a collection that stores elements in a specific order, typically following the First-In-First-Out (FIFO) principle.

// Queue allows for efficient insertion and removal of elements, making it suitable for scenarios where elements need to be processed in the order they were added.

// Queue does not allow random access to elements, meaning you cannot access elements by index like in a List.

// Queue is not synchronized, meaning it is not thread-safe.

// Common implementations of Queue include LinkedList, PriorityQueue, and ArrayDeque.

// Queue is generally preferred when you need to process elements in a specific order, such as in task scheduling or event handling.

// Common methods in Queue include offer(), poll(), peek(), and remove().

// QueueDemo class demonstrates the basic usage of Queue in Java.

public class QueueDemo {

	public static void main(String[] args) {

		Queue<String> queue = new java.util.LinkedList<>(); // Creating a Queue instance using LinkedList

		// Adding elements to the Queue
		queue.offer("Element 1"); // Using offer() to add an element, which returns false if the Queue is full
		queue.add("Element 2"); // Using add() to add an element, which throws an exception if the Queue is full
		queue.offer("Element 3");
		queue.add("Element 4");
		queue.offer("Element 5");

		Iterator<String> iterator = queue.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next()); // Displaying the elements in the Queue using an iterator
		}

		queue.poll(); // Removing the head of the Queue, which is "Element 1"
		System.out.println("After poll(): " + queue); // Displaying the elements after polling

		queue.remove("Element 3"); // Removing a specific element from the Queue
		System.out.println("After remove('Element 3'): " + queue); // Displaying the elements after removing "Element 3"

		System.out.println("Peek at head of Queue: " + queue.peek()); // Peeking at the head of the Queue, which is
																		// "Element 2"

		System.out.println("Queue size: " + queue.size()); // Displaying the size of the Queue

	}

}
