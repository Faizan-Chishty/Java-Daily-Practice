package com.FileHandling;

import java.io.File;
import java.io.IOException;

// very important area in every programming language
// -> below are the common file operations

//1) Create File
//2)Delete file
//3) Write the data to file
//4)Delete the file 

// To perform file operation java language provided one predefined class java.io.File
// java .io package contains set of classes & interfaces to perform input and output operations

public class Demo {

	public static void main(String[] args) throws IOException {

		File f1 = new File("E:\\MCA Registration\\PlC");

//			String[] arr = f1.list();
//			for (String string : arr) {
//				System.out.println(string);
//			}
		String[] arr = f1.list();
		for (String name : arr) {
			File f2 = new File(f1, name);
			if (f2.isFile()) {
				System.out.println("File :" + name);
			} else if (f2.isDirectory()) {
				System.out.println("Directory :" + name);
			}
		}
//			if(file.exists()) {
//			System.out.println( file.getAbsolutePath());
//			//System.out.println(file.delete());
//		}
	}

}
