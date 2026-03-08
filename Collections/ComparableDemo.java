package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// ComparableDemo is a class that demonstrates the use of the Comparable interface in Java.

// The Comparable interface is used to define a natural ordering for objects of a class.

// Classes that implement Comparable can be sorted using the Collections.sort() method or Arrays.sort() method.

// The compareTo() method is defined in the Comparable interface and is used to compare the current object with another object of the same type.

// The compareTo() method returns a negative integer, zero, or a positive integer if the current object is less than, equal to, or greater than the specified object, respectively.

// To use Comparable, a class must implement the Comparable interface and override the compareTo() method.

// The ComparableDemo class serves as a placeholder for demonstrating the Comparable interface and its usage in Java.

// This class can be extended to include examples of classes that implement Comparable and demonstrate sorting of objects.

public class ComparableDemo {
	public static void main(String[] args) {

		List<Student> std = new ArrayList<>();

		std.add(new Student(1, "John", 20));
		std.add(new Student(2, "Alice", 22));
		std.add(new Student(30, "Bob", 19));
		std.add(new Student(4, "Charlie", 21));
		std.add(new Student(54, "Diana", 23));
		std.add(new Student(64, "Eve", 18));
		std.add(new Student(7, "Frank", 25));

		Collections.sort(std);

		for (Student s : std) {
			System.out.println(s);
		}
	}

}
