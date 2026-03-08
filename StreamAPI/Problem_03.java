package com.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Write a java program to get MAZ ,MIN,AVG salary from given employees data	

public class Problem_03 {
	public static void main(String[] args) {

		Employees emp1 = new Employees("Faizan", 100000, 001);
		Employees emp2 = new Employees("Adnan", 0, 002);
		Employees emp3 = new Employees("Affan", 50000, 003);
		Employees emp4 = new Employees("Furkhan", 10000, 003);
		Employees emp5 = new Employees("Aman", 24000, 004);
		Employees emp6 = new Employees("HazratUmar", 55000, 005);
		Employees emp7 = new Employees("MaulaAli", 60000, 006);
		Employees emp8 = new Employees("KhalidBinWalid", 70000, 007);
		Employees emp9 = new Employees("Khatija", 30000, 8);

		List<Employees> emps = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8, emp9);

		Optional<Employees> maxSalary = emps.stream().collect(Collectors.maxBy(Comparator.comparing(em -> em.salary)));
		System.out.println("Max Salary :" + maxSalary.get().salary);

		Optional<Employees> minSalary = emps.stream().collect(Collectors.minBy(Comparator.comparing(i -> i.salary)));
		System.out.println("Min Salary :" + minSalary.get().salary);

		Double avgSalary = emps.stream().collect(Collectors.averagingDouble(e -> e.salary));
		System.out.println("Avg Salary"+avgSalary);

	}
}

class Employees {
	String name;
	double salary;
	int id;

	Employees(String name, double salary, int id) {
		
		this.name = name;
		this.salary= salary;
		this.id = id;
	}

	@Override
	public String toString() {
		return "Employees [name=" + name + ", salary=" + salary + ", id=" + id + "]";
	}
}
