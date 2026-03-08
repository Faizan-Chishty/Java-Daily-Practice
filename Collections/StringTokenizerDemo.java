package com.Collections;

import java.util.StringTokenizer;

// The StringTokenizerDemo class demonstrates the use of StringTokenizer in Java.

// StringTokenizer is a legacy class that is used to break a string into tokens based on specified delimiters.

// It is part of the java.util package and is used when you need to parse a string into smaller parts.

// StringTokenizer is not synchronized, meaning it is not thread-safe.

// It is generally preferred when you need to tokenize a string without the overhead of regular expressions.

// StringTokenizer is a part of the Java Collections Framework and was introduced in JDK 1.0.

// StringTokenizer is useful for simple string parsing tasks where you want to split a string into tokens based on delimiters.

public class StringTokenizerDemo {

	public static void main(String[] args) {

		String str = "Java,Python,C++,JavaScript";
		StringTokenizer tokenizer = new StringTokenizer(str, ",");

		System.out.println("Tokens in the string:");
		while (tokenizer.hasMoreTokens()) {
			System.out.println(tokenizer.nextToken());
		}

		System.out.println("Total number of tokens: " + tokenizer.countTokens());
		System.out.println("String after tokenization: " + str);
		// Note: The original string remains unchanged after tokenization.
		// Note: StringTokenizer does not modify the original string.
		// It simply provides a way to iterate over the tokens in the string.
	}

}
