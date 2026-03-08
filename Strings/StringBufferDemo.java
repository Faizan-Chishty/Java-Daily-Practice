package com.Strings;

// StringBuffer is predefined class in java.lang package
// it is mutable(we can modify our program)
// StringBuffer is used to store group of character
// StringBuffer is thread safe (only one thread can acces at a time)

public class StringBufferDemo {
	public static void main(String[] args) {
		StringBuffer sb =new StringBuffer("hi");
		System.out.println(sb);
	}

}
