package com.Oops;

      ///  Class & Objects
    /// Take a Doctor class with a doctorName and doctorAge as properties
   /// create Excersice_04 with print method to print a Doctor data 

public class Excersice_04 {

	public static void main(String[] args) {
		Excersice_04 ex = new Excersice_04();
		Doctor dr = new Doctor();
		ex.print(dr);

	}

	void print(Doctor dr) {
		System.out.println(dr.drAge);
		System.out.println(dr.drName);
	}

}

class Doctor {
	int drAge = 22;
	String drName = "Faizan";
}
