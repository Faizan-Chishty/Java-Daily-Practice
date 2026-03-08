package com.Oops;

public class Overriding_02 {

	public static void main(String[] args) {
	 SBIBank b1 =new SBIBank();
	 SBIBank b2 = new SBIBank();
	  boolean bankObjStatus = b1.equals(b2);// compare address/hashcode of object in super class object class(granparent class)
	  System.out.println("Both bank are equal ?"+bankObjStatus);
	  
	  
	  String s1 =new String("Faizan");
	  String s2 =new String("Faizan");
	  boolean stringObjStatus = s1.equals(s2);// compare content of string // string class object overide object class object
	  System.out.println("Both String are equal ?"+stringObjStatus);

	}

}
