package com.FileHandling;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class QuestionAssignment_02 {
	public static void main(String[] args) throws Exception {
		
		
		BufferedReader br2= new BufferedReader(new FileReader("C:\\Users\\91848\\Desktop\\Legend\\file 2.txt"));
		BufferedReader br= new BufferedReader(new FileReader("C:\\Users\\91848\\Desktop\\Legend\\file 1.txt"));
		
		String line1=br.readLine();
		String line2=br2.readLine();
		
		
	}
	

}
