package com.Oops;
                   // Class & Objects //

       // Take employee class with id and salary as property 
       // Take Excersice_02 and write the method to print object data
      /// call print method from main method
public class Excersice_02 {

	public static void main(String[] args) {
		Excersice_02 ex = new Excersice_02();
		Employee e = new Employee();
		e.id = 3;
		e.salary = 34983;
		ex.print(e);

	}

	 void print(Employee e) {
		System.out.println(e.id);
		System.out.println(e.salary);
	}

}

class Employee {
	int id;
	double salary;
}
