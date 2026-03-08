package com.Strings;
// This method replace the String from specified start index to the end inedx.

public class StringBuffer_replace {
	public static void main(String[] args) {
		StringBuffer sb =new StringBuffer("Hello World");
		sb.replace(0, 5, "Faizan");
		System.out.println(sb);
	}

}
