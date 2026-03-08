package com.Java8;

import java.util.ArrayList;
import java.util.List;

public class LambdaDemo4 {
	
	public static void main(String[] args) {
		List<Integer> l =new ArrayList();
		l.add(10);
		l.add(250);
		l.add(3);
		l.add(540);
		l.add(0);
		l.add(6); 
		l.add(70);
		l.add(100);
		
	 // Using lambda expression to sort the list in descending order
		
		l.sort((a, b) -> b.compareTo(a));
		System.out.println("Sorted List in Descending Order: " + l);
		
		
	}

}
