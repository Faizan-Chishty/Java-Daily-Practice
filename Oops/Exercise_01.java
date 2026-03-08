package com.Oops;

                   /// Class & Objects///
public class Exercise_01 {

	public static void main(String[] args) {
		Exercise_01 e = new Exercise_01();
		Fuck f = new Fuck();
		f.gender = 'M';
		f.id = 8;
		f.marks = 442;
		f.name = "FuckYou";
		e.print(f);

	}

	void print(Fuck f) {
		System.out.println(f.gender + " " + f.id + " " + f.marks + " " + f.name);
	}

}

class Fuck {
	char gender;
	int id;
	double marks;
	String name;

}
