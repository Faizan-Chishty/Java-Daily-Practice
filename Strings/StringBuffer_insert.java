package com.Strings;
// This method is used to insert one string into another 
public class StringBuffer_insert {
	public static void main(String[] args) {
		StringBuffer sb =new StringBuffer("test");
		sb.insert(2, 123);
		System.out.println(sb);
	
		sb.insert(1, "faizan");
		System.out.println(sb);
	}

}
