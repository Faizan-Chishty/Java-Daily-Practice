package com.Employee_Payroll_System_Project;

public class FulltimeEmployee extends Employee {

	private double monthlySalary;

	public FulltimeEmployee(String name, int id, double monthlySalary) {
		super(name, id);
		this.monthlySalary = monthlySalary;
	}

	@Override
	public double calculateSalary() {
		// TODO Auto-generated method stub
		return monthlySalary;
	}

}
