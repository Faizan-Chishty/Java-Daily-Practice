package com.Employee_Payroll_System_Project;

public abstract class Employee {
	private int id;
	private String name;

	public Employee(String name, int id) {
		this.name = name;
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public abstract double calculateSalary();

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ",salary=" + calculateSalary() + "]";
	}

}
