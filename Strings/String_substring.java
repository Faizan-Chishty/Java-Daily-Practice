package com.Strings;
// substring() method is one of the only method in java that not follow nameing covention means it is not case sensetive
// substring method is used to get some part of characters in string based on starting inex value to last index value
public class String_substring {
	
	public static void main(String[] args) {
		String str="Faizan";
		System.out.println(str.substring(0,3)); // it will give 0th to 3 -1 value means index 0 to 2
		System.out.println(str.substring(0));// it will give all 0 to last index charachters
		System.out.println(str.substring(3));// it will skip starting 3 index 
	}

}
