package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {

	public static void main(String[] args) {

		List<EmployeeDemo> empList = new ArrayList<>();

		empList.add(new EmployeeDemo(1, 25, "Alice", 50000));
		empList.add(new EmployeeDemo(2, 30, "Bob", 60000));
		empList.add(new EmployeeDemo(3, 28, "Charlie", 55000));
		empList.add(new EmployeeDemo(14, 35, "David", 70000));
		empList.add(new EmployeeDemo(50, 22, "Eve", 48000));
		empList.add(new EmployeeDemo(46, 40, "Frank", 80000));
		empList.add(new EmployeeDemo(74, 29, "Grace", 52000));
		empList.add(new EmployeeDemo(8, 33, "Hannah", 65000));
		empList.add(new EmployeeDemo(94, 27, "Ian", 53000));
		empList.add(new EmployeeDemo(10, 31, "Jack", 72000));

		// Sorting the employee list by age using a custom comparator
		Collections.sort(empList, new Comparator<EmployeeDemo>() {
			@Override
			public int compare(EmployeeDemo e1, EmployeeDemo e2) {
				return Integer.compare(e1.id, e2.id); // Sorting by age in ascending order
			}
		});
		
		for (EmployeeDemo emp : empList) {
			System.out.println(emp);
		}
		
		System.out.println("==========================");
		
		Collections.sort(empList, new Comparator<EmployeeDemo>() {
			@Override
			public int compare(EmployeeDemo e1, EmployeeDemo e2) {
				return Integer.compare(e1.salary, e2.salary); // Sorting by salary in ascending order
			}
		});
		
		for (EmployeeDemo emp : empList) {
			System.out.println(emp);
		}
		
		System.out.println("==========================");
		
		Collections.sort(empList, new Comparator<EmployeeDemo>() {
			@Override
			public int compare(EmployeeDemo e1, EmployeeDemo e2) {
				return e1.name.compareTo(e2.name); // Sorting by name in alphabetical order
			}
		});
		for (EmployeeDemo emp : empList) {
			System.out.println(emp);
		}
		System.out.println("==========================");
		
		
		Collections.sort(empList, new Comparator<EmployeeDemo>() {
			@Override
			public int compare(EmployeeDemo e1, EmployeeDemo e2) {
				return Integer.compare(e1.age, e2.age); // Sorting by age in ascending order
			}
		});

	}
	

}
