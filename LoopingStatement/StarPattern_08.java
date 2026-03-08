package com.LoopingStatement;

public class StarPattern_08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         
		for(int i=1; i<=8;i++) {
			for(int j=7;j>=i;j--) {
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++) {
				System.out.print(" *");
			}
			System.out.println();
		}
	}

}
