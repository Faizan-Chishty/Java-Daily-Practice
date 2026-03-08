package com.Collections;

import java.util.Comparator;

public class EmployeeDemo implements Comparator<EmployeeDemo> {
	
	int id ;
	int age ;
	String name ;
	int salary ;
	public EmployeeDemo(int id, int age, String name, int salary) {
		this.id = id;
		this.age = age;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "EmployeeDemo [id=" + id + ", age=" + age + ", name=" + name + ", salary=" + salary + "]";
	}
	@Override
	public int compare(EmployeeDemo e1, EmployeeDemo e2) {
		// Sorting by age in ascending order
		return Integer.compare(e1.age, e2.age);
	}

}
