package com.Collections;

// LinkedList is a part of the Java Collections Framework and implements the List interface.
// It is a doubly-linked list implementation of the List and Deque interfaces.
// LinkedList allows for efficient insertion and removal of elements at both ends of the list.
// It can also be used as a queue or stack due to its Deque interface implementation.
// LinkedList is not synchronized, meaning it is not thread-safe.
// It is generally preferred when frequent insertions and deletions are required, especially at the beginning or end of the list.
// In linked list, each element (node) contains a reference to the next and previous nodes, allowing for efficient traversal in both directions.
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListDemo {

	public static void main(String[] args) {

		LinkedList ll = new LinkedList();

		ll.add("Faizan");
		ll.add("Java");
		ll.add(100);
		ll.add(200.5);
		ll.add(true);
		ll.add('A');
		ll.add(null); // Adding null element
		ll.add("Faizan"); // Adding duplicate element
		ll.add(100); // Adding duplicate element
		System.out.println(ll);

		System.out.println("==========================");
		ll.clear(); // Clear the linked list
		System.out.println(ll);
		System.out.println("==========================");
		// Adding elements again after clearing the linked list
		ll.add("Python");
		ll.add("Collections");
		ll.add(300);
		ll.add(400.75);
		ll.add(false);
		ll.add('B');
		ll.add(null); // Adding null element
		ll.add("Python"); // Adding duplicate element
		ll.add(0, "Faizan"); // Insert element at index 0
		System.out.println(ll);
		System.out.println("==========================");
		ll.get(0); // Get element at index 0
		System.out.println("Element at index 0: " + ll.get(0));
		System.out.println("==========================");
		ll.remove(0); // Remove element at index 0
		System.out.println("After removing element at index 0: " + ll);
		System.out.println("==========================");
		// Retrieving elements using for-each loop
		System.out.println("Retrieving elements using for-each loop:");
		for (Object obj : ll) {
			System.out.println(obj);
		}
		System.out.println("==========================");
		// Retrieving elements using for loop
		System.out.println("Retrieving elements using for loop:");
		for (int i = 0; i < ll.size(); i++) {
			System.out.println(ll.get(i));
		}
		System.out.println("==========================");
		// Retrieving elements using iterator
		System.out.println("Retrieving elements using iterator:");
		java.util.Iterator it = ll.iterator();
		while (it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("==========================");
		// Retrieving elements using descending iterator
		System.out.println("Retrieving elements using descending iterator:");
		java.util.Iterator descendingIt = ll.descendingIterator();
		while (descendingIt.hasNext()) {
			System.out.println(descendingIt.next());
		}
		System.out.println("==========================");
		// Checking privious and next elements
		System.out.println("Checking previous and next elements:");
		ListIterator listIt = ll.listIterator();
		while (listIt.hasNext()) {
			System.out.println("Checking NextElement :" + listIt.next());
		}
		System.out.println("==========================");
		// Checking previous and next elements in reverse order
		System.out.println("Checking previous and next elements in reverse order:");
		while (listIt.hasPrevious()) {
			System.out.println("Checking PriviousElements :" + listIt.previous());
		}
		System.out.println("==========================");

		// Inserting element at index 2
		ll.add(2, "Inserted Element");
		System.out.println("After inserting element at index 2: " + ll);
		System.out.println("==========================");

		System.out.println("Getting value :" + ll.get(8)); /// Retreiving element is worst case in LinkedList O(n) time
															/// complexity
		// LinkedList does not support random access like ArrayList, so getting an
		// element by index is O(n) time complexity.
		// LinkedList is not designed for fast random access, so accessing elements by
		// index is less efficient compared to ArrayList.
		// LinkedList is optimized for insertion and deletion operations, especially at
		// the beginning or end of the list.
		/// Cause retreiving in linkedlist is very slow process is checking one by one
		/// index value
	}

}
