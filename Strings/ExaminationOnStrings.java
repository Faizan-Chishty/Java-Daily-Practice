package com.Strings;

public class ExaminationOnStrings {
	public static void main(String[] args) {

//Q1) Write a java program to count the total number of occurances in a given character in String.
		// String s ="java";
		// Char ='a';
		// Output:2

//		String s ="java";
//		char ch='a';	
//		int count=0;
//		for( int i=0;i<s.length();i++) {
//			if(s.charAt(i)=='a') {
//				
//				count++;
//			}
//		}
//		System.out.println(count);
//=======================================================================
		// Q2) Write a java Program to reverse a string
		// input ="java";
		// output="avaj";

//		StringBuffer sb=new StringBuffer("Java");
//		System.out.println(sb.reverse());
//		System.err.println("===========Another Way========== ");
//		
//		String str="Java";
//		String rev="";
//		for(int i=str.length()-1;i>=0;i--) {
//		    rev=rev+ str.charAt(i);
//		}
//		System.out.println(rev);

//======================================================================
		// Q3) Write a java program to check given string is paindrome or not

//		String s ="madam";
//		String s1="";
//		
//		for(int i=s.length()-1;i>=0;i--) {
//			s1 =s1+ s.charAt(i);
//		}
//		if(s.equals(s1)) {
//			System.out.println("Palindrome");
//		}
//		else {
//		System.out.println("Not Palindrome");
//		}
//=======================================================================
		// Q4) Write a java program to check whether two string are anagram or not
		// keep & peek => this is an anagram
		// race & care => this is an anagram
		// Ashok & kosha => this an anagram
		// book & bommb => not an anagram
//		
//		String s1 ="keep";
//		String s2 ="peek";
//		String s3 ="race";
//		String s4 ="care";
//		String s5 ="book";
//		String s6="bomb";
//		
//	char[]c1=s1.toCharArray();
//		char[]c2=s2.toCharArray();
//		char[]c3=s3.toCharArray();
//		char[]c4=s4.toCharArray();
//		char[]c5=s5.toCharArray();
//		char[]c6=s6.toCharArray();
//		
//	
//		Arrays.sort(c1);
//		Arrays.sort(c2);
//		Arrays.sort(c3);
//		Arrays.sort(c4);
//		Arrays.sort(c5);
//		Arrays.sort(c6);
//		
//		if(Arrays.equals(c1, c2)) {
//			System.out.println("This as an anagram");
//		}
//		if(Arrays.equals(c3, c4)) {
//			System.out.println("This is an anagram");
//		}
//		 if(Arrays.equals(c5, c6)) {
//			System.out.println("This is an anagram");
//		}
//		 else{
//			System.out.println("Not an anagram");
//		}
//=========================================================
		// Q5)Write a java program to Swap Two Strings Variables
		// Without using Third Variable
		// input :
		// String a ="java";
		// String b="program";
		// output :
		// String a ="program";
		// String b ="java";
//		String a ="Java";
//		String b ="Program";
//         a=a+b;
//         b= a.substring(0 , a.length()- b.length());
//         a= a.substring(b.length());
//         System.out.println(a);
//         System.out.println(b);
//=========================================================
//	   Q6) Write a java program to remove All Vowels from String
//		 input ;Hello, I love My India
//		 output: Hll,lv My nd
		// String str6 = "Hello , i Love My india";
//	str6=str6.replaceAll("[aeiouAEIOU]","");
//	System.out.println(str6);
//=======Another Way========		
//		for(int i=0;i<str6.length();i++) {
//
//		char cs=str6.charAt(i);
//		if(cs=='a'||cs=='e'||cs=='i'||cs=='o'||cs=='u') {
//	     	continue; 
//		}
//		System.out.print(cs);
//		}
//=========================================================
		// Q7) Write a java program to reverse a each word in given String
		// input : Hello My Friend
		// Output: olleH yM dneirF
//		String s="Hello My Friend";
//		  String[] arr = s.split(" ");
//		  for(int i=0;i<arr.length;i++) {
//			  String x = arr[i];
//		 StringBuffer sb=new StringBuffer(x);
//		  sb.reverse();
//		  System.out.print(" "+sb);
		// }

		// Q 8) Write a java program to count no.of words in String.
		// Input : I Love programming
		// Output : 3
		String str = "I Love programming";
		String[] split = str.split(" ");// when in that string lot of space then use str.split(" +")
		System.out.println(split.length);

	}
}
