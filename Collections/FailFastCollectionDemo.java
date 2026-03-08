package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class FailFastCollectionDemo {
	public static void main(String[] args) {
		
		
		List<Integer> li = new ArrayList<>();
		
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(40);
		li.add(50);
		li.add(60);
		li.add(70);
		li.add(80);
		li.add(90);
		li.add(100);
		
		for (Integer i : li) {
			System.out.println(i);
			if (i == 50) {
				// Attempting to modify the collection while iterating
				li.add(200); // This will throw a ConcurrentModificationException
			}
		}
	}

}
