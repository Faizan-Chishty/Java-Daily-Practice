package com.Strings;
// Write a java program to combine two Strings

public class LogicalPrograms_01 {
	public static void main(String[] args) {

		String str = "Faizan";
		String str2 = " Chishty";
		System.out.println(str.concat(str2));

		System.out.println("======Another Way=====");
		StringBuffer sbf = new StringBuffer("Faizan");
		sbf.append(" Chishty");
		System.out.println(sbf);

		System.out.println("=====Another Way=====");
		StringBuilder sbl = new StringBuilder("Faizan");
		sbl.append(" Chishty");
		System.out.println(sbl);
	}

}
