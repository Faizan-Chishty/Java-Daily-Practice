package com.ConditionalStatement;

// Syntax :

// if(condition 1){
// (statement)

// }else if(condition 2) ::else if kitne baar bhi le skte:: {
// (statement)

// }else{
// (statement)
//}

public class IfElseLadder_01 {

	public static void main(String[] args) {
		int a =5;
		
		if(a>0) {
			System.out.println("a is positive number : ");
		}
		else if (a<0) {
			System.out.println(" a is negative number");
		}
		else {
			System.out.println(" a is zero");
		}

	}

}
