package com.Java8;

import java.util.StringJoiner;

// StringJoiner is a utility class that helps in constructing a sequence of characters separated by a delimiter.
// It is particularly useful for creating strings with a specific format, such as CSV or JSON-like structures.
// It allows you to specify a delimiter, a prefix, and a suffix for the string being constructed.
// StringJoiner is part of the java.util package and was introduced in Java 8.
public class StringJoinerDemo {
	
	public static void main(String[] args) {
		
		StringJoiner sj =new StringJoiner(" ");
		sj.add("Hello");
		sj.add("World");
		
		System.out.println("StringJoiner Output: " + sj.toString()); // Hello World
		
		StringJoiner sj2 = new StringJoiner(", ", "[", "]");
		sj2.add("Apple");
		sj2.add("Banana");
		sj2.add("Cherry");
		System.out.println("StringJoiner with Prefix and Suffix: " + sj2.toString()); // [Apple, Banana, Cherry]
	}

}
