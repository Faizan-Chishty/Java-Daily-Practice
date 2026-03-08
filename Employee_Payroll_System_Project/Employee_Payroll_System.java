package com.Employee_Payroll_System_Project;

public class Employee_Payroll_System {

	public static void main(String[] args) {

		PayrollSystem payrollSystem = new PayrollSystem();
		FulltimeEmployee emp1 = new FulltimeEmployee("Faizan", 1, 100000);
		PartTimeEmployee emp2 = new PartTimeEmployee("Azim", 2, 400, 40);

		payrollSystem.addEmployee(emp1);
		payrollSystem.addEmployee(emp2);
		System.out.println("Initial Employee Details: ");
		payrollSystem.displayEmployees();

		System.out.println("Removing Employees:  ");
		payrollSystem.removeEmployee(2);
		;

		System.out.println("Remaining Employees Details: ");
		payrollSystem.displayEmployees();

	}

}
