package com.Collections;

// ArrayDeque is a part of the Java Collections Framework and implements the Deque interface.

// It is a resizable array implementation of the Deque interface, which allows for efficient insertion and removal of elements at both ends of the queue.

// ArrayDeque does not allow null elements, meaning you cannot add null values to the deque.

// ArrayDeque is not synchronized, meaning it is not thread-safe.

// ArrayDeque is generally preferred when you need a double-ended queue that allows for efficient insertion and removal of elements at both ends, such as in task scheduling or event handling.

// Common methods in ArrayDeque include addFirst(), addLast(), removeFirst(), removeLast(), peekFirst(), peekLast(), and pollFirst().

// ArrayDequeDemo class demonstrates the basic usage of ArrayDeque in Java.

 import java.util.ArrayDeque;
import java.util.Queue;
 
public class ArrayDequeDemo {
	public static void main(String[] args) {
		
		Queue<String> arrayDeque = new ArrayDeque<>(); // Creating an ArrayDeque instance
		
		// Adding elements to the ArrayDeque
		arrayDeque.add("Element 1"); // Using add() to add an element, which throws an exception if the Deque is full
		arrayDeque.add("Element 2");
		arrayDeque.add("Element 3");
		arrayDeque.add("Element 4");
		arrayDeque.add("Element 5");
		
		System.out.println("ArrayDeque Elements: " + arrayDeque); // Displaying the elements in the ArrayDeque
		
		System.out.println("=======================================");
		
		System.out.println("Peek at head of ArrayDeque: " + ((ArrayDeque<String>) arrayDeque).peekFirst()); // Peeking at the head of the ArrayDeque
		
		System.out.println("=======================================");
		
		((ArrayDeque<String>) arrayDeque).removeFirst(); // Removing the head of the ArrayDeque, which is "Element 1"
		System.out.println("After removeFirst(): " + arrayDeque); // Displaying the elements after removing the first element
		
		System.out.println("=======================================");
		
		System.out.println("ArrayDeque size: " + arrayDeque.size()); // Displaying the size of the ArrayDeque
		
		System.out.println("=======================================");
		
		System.out.println("Is ArrayDeque empty? " + arrayDeque.isEmpty()); // Check if the ArrayDeque is empty
		
		System.out.println("=======================================");
		
		System.out.println("Does ArrayDeque contain 'Element 2'? " + arrayDeque.contains("Element 2")); // Check if the ArrayDeque contains a specific element
		
	}
	
	
	
	
	
	
	

}
