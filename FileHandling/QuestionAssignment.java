package com.FileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class QuestionAssignment {
	public static void main(String[] args) throws Exception {
		BufferedReader br =new BufferedReader(new FileReader("C:\\Users\\91848\\Desktop\\Legend\\file 1.txt"));
		BufferedReader br2= new BufferedReader(new FileReader("C:\\Users\\91848\\Desktop\\Legend\\file 2.txt"));
		
		PrintWriter pr =new PrintWriter("C:\\Users\\91848\\Desktop\\Legend\\file 3.txt");
		
		String line1=br.readLine();
		String line2=br2.readLine();
		
		while(line1!=null|| line2!=null ) {
			if(line1!=null) {
				pr.println(line1);
				line1=br.readLine();
			}
			if(line2!=null) {
				pr.println(line2);
				line2=br.readLine();
			}
		}
		br.close();
		br2.close();
		pr.flush();
		
		System.out.println("Both File are Merged into 3rd File :");
		
		
	}

}
