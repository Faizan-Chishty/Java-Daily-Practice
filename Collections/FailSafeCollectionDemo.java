package com.Collections;



import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafeCollectionDemo {
	public static void main(String[] args) {
		
		
		CopyOnWriteArrayList<Integer> li = new CopyOnWriteArrayList<>();
		
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		
		
		for (Integer i : li) {
			System.out.println(i);
			if (i == 30) {
				// Attempting to modify the collection while iterating
				li.add(200); // This will not throw an exception
			}
		}
		
		System.out.println("After modification:");
		for (Integer i : li) {
			System.out.println(i); // This will print the modified list without any exception
		}
	}

}
