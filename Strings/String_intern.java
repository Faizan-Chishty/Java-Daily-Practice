package com.Strings;
// It is used to access the object from scp memory.

public class String_intern {
	public static void main(String[] args) {
		String str="FAIZAN";
		String str2=str.intern();
		System.out.println(str==str2);
			}
}
