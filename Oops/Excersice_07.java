package com.Oops;
// Class & Objects

// Write a java method to return college data(id,name) 

public class Excersice_07 {
	College clg() {
		College clg = new College();
		clg.id = 48;
		clg.Name = "Faizan";
		return clg;

	}

	public static void main(String[] args) {
		Excersice_07 ex = new Excersice_07();
		College clg = ex.clg();
		System.out.println(clg.id + " "+clg.Name);

	}

}

class College {
	int id;
	String Name;
}
