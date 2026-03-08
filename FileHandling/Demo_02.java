package com.FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;

// Q) Write a java program to find how many characters ,how many words and how many lines avaliable in file
public class Demo_02 {
	public static void main(String[] args) {

		int charCount  = 0;
		int wordsCount = 0;
		int linesCount = 0;

		File path = new File("C:\\Users\\91848\\Desktop\\faizan.txt");
		try {
			FileReader fr = new FileReader(path);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			BufferedReader br = new BufferedReader(new FileReader(path));
			String line = br.readLine();
			if (line != null) {
				linesCount++;
				// words
				String[] words = line.split(" ");
				wordsCount = linesCount + words.length;
				for (String word : words) {
					charCount = charCount + word.length();
				}
				line = br.readLine();
			}
			System.out.println("total lines :" + linesCount);
			System.out.println("total words :" + wordsCount);
			System.out.println("total chars :" + charCount);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
