package com.Collections;

import java.util.Stack;

/// Stack is a part of the Java Collections Framework and implements the Deque interface.
/// It is a last-in-first-out (LIFO) data structure.
/// Stack allows for efficient insertion and removal of elements at the top of the stack.
/// It is not synchronized, meaning it is not thread-safe.
/// It is generally preferred when you need to manage a collection of elements in a LIFO manner.
///// Stack is a legacy class in Java, introduced in JDK 1.0.
///// Stack is part of the Java Collections Framework, but it is not commonly used in modern Java applications.
///// Stack is a subclass of Vector, which means it inherits methods from the Vector class.

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> books = new Stack<>();

		books.push("Java");
		books.push("Python");
		books.push("DSA");

		System.out.println("Top element: " + books.peek()); // DSA

		System.out.println("Removed: " + books.pop()); // DSA removed

		System.out.println("Is empty? " + books.empty()); // false

		System.out.println("Stack size: " + books.size()); // 2

		System.out.println("Added to Top: "+ books.push("Faizan")); // Faizan added to stack

		System.out.println("Position of Java: " + books.search("Java")); // 1
		
		for (String book : books) {
			System.out.println(book);
		}
	}
}
