package com.StreamAPI.Questions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Solutions {

	public static void main(String[] args) {

		List<Employee> employeeList = new ArrayList<Employee>();
		employeeList.add(new Employee(1, "Jhansi", 32, "Female", "HR", 2011, 25000.0));
		employeeList.add(new Employee(2, "Smith", 25, "Male", "Sales", 2015, 13500.0));
		employeeList.add(new Employee(3, "David", 29, "Male", "Infrastructure", 2012, 18000.0));
		employeeList.add(new Employee(4, "Orlen", 28, "Male", "Development", 2014, 32500.0));
		employeeList.add(new Employee(5, "Charles", 27, "Male", "HR", 2013, 22700.0));
		employeeList.add(new Employee(6, "Cathy", 43, "Male", "Security", 2016, 10500.0));
		employeeList.add(new Employee(7, "Ramesh", 35, "Male", "Finance", 2010, 27000.0));
		employeeList.add(new Employee(8, "Suresh", 31, "Male", "Development", 2015, 34500.0));
		employeeList.add(new Employee(9, "Gita", 24, "Female", "Sales", 2016, 11500.0));
		employeeList.add(new Employee(10, "Mahesh", 38, "Male", "Security", 2015, 11000.5));
		employeeList.add(new Employee(11, "Gouri", 27, "Female", "Infrastructure", 2014, 15700.0));
		employeeList.add(new Employee(12, "Nithin", 25, "Male", "Development", 2016, 28200.0));
		employeeList.add(new Employee(13, "Swathi", 27, "Female", "Finance", 2013, 21300.0));
		employeeList.add(new Employee(14, "Buttler", 24, "Male", "Sales", 2017, 10700.5));
		employeeList.add(new Employee(15, "Ashok", 23, "Male", "Infrastructure", 2018, 12700.0));
		employeeList.add(new Employee(16, "Sanvi", 26, "Female", "Development", 2015, 28900.0));

		// Q.1) How many male and female employees are there in the organization ?

		/*
		 * Map<String, Long> map = employeeList.stream()
		 * .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		 * System.out.println(map);
		 */

		// Q.2) Print the name of all departments in the organization ?

		// employeeList.stream().map(Employee::getDepartment).distinct().forEach(System.out::println);

		// Q.3)What is the average age of male and female employees ?

		/*
		 * Map<String, Double> map3 = employeeList.stream()
		 * .collect(Collectors.groupingBy(Employee::getGender,
		 * Collectors.averagingDouble(Employee::getAge)));
		 * System.out.println(map3);Faizan
		 */

//	     Q.4) Get the details of highest paid employee in the organization ?

		/*
		 * Optional<Employee> optional = employeeList.stream()
		 * .collect(Collectors.maxBy(Comparator.comparing(Employee::getSalary)));
		 * 
		 * if (optional.isPresent()) { Employee employee = optional.get();
		 * System.out.println(employee); }
		 */

//		Q.5) Get the names of all employees who have joined after 2015 ?

		/*
		 * employeeList.stream() .filter(emp -> emp.yearOfJoining >2015) .map(e ->
		 * e.name) .forEach(System.out::println);
		 */

//		Q.6) Count the number of employees in each department ?

		/*
		 * Map<String, Long> collect = employeeList.stream()
		 * .collect(Collectors.groupingBy(Employee::getDepartment,
		 * Collectors.counting())); System.out.println(collect);
		 */

//		Q.7) What is the avarageSalary of each Department ?

		/*
		 * Map<String, Double> collect = employeeList.stream().collect(
		 * Collectors.groupingBy(Employee::getDepartment,
		 * Collectors.averagingDouble(Employee::getSalary)));
		 * System.out.println(collect);
		 */

//		Q.8) Get the details of youngest male employee in the Development department ?

		/*
		 * Optional<Employee> optional = employeeList.stream() .filter(e ->
		 * e.getGender().equals("Male") && e.getDepartment().equals("Development"))
		 * .min(Comparator.comparing(Employee::getAge));
		 * 
		 * if(optional.isPresent()) { System.out.println(optional.get()); }
		 */

//       Q.9)Who has the most working experience in the organization ?

		/*
		 * Optional<Employee> collect = employeeList.stream()
		 * .collect(Collectors.minBy(Comparator.comparing(Employee::getYearOfJoining)));
		 * if(collect.isPresent()) { System.out.println(collect.get()); }
		 */

//	     Q.10)	How many male and female employees are there in the Sales team ?

		/*
		 * Map<String,Long> collect = employeeList.stream().filter(emp ->
		 * emp.getDepartment().equals("Sales"))
		 * .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		 * System.out.println(collect);
		 */

//		Q.11) What is the avarage salary of male and female employess?

		/*
		 * Double collect =
		 * employeeList.stream().collect(Collectors.averagingDouble(Employee::getSalary)
		 * ); System.out.println(collect);
		 */

//		Q.12) List down the names of all employees in each department 

		/*
		 * Map<String, List<String>> collect =
		 * employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment
		 * ,Collectors.mapping(Employee::getName,Collectors.toList())));
		 * collect.forEach((dept, names) -> System.out.println(dept + " : " + names));
		 */

		
//		Q.13) What is the average salary and total salary of the whole organization ?
		
		/*
		 * Double averageSalary =
		 * employeeList.stream().collect(Collectors.averagingDouble(Employee::getSalary)
		 * ); double totalSalary =
		 * employeeList.stream().mapToDouble(Employee::getSalary).sum();
		 * System.out.println("Averge Salary :" + averageSalary);
		 * System.out.println("Total Salary :" + totalSalary);
		 */		
		
//		Q.14) Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years ?
		
		/*
		 * Map<Boolean,List<Employee>> map =
		 * employeeList.stream().collect(Collectors.partitioningBy(emp ->
		 * emp.getAge()<=25)); System.out.println("Employees with age <=25");
		 * map.get(true).forEach(System.out::println);
		 * 
		 * System.out.println("\nEmployees with age >=25");
		 * map.get(false).forEach(System.out::println);
		 */


//		Q.15) Who is the oldest employee in the organization?
		
		/*
		 * Optional<Employee> optional =
		 * employeeList.stream().collect(Collectors.maxBy(Comparator.comparing(Employee:
		 * :getAge)));
		 * 
		 * if(optional.isPresent()) { System.out.println(optional.get()); }
		 */
		
		
	    System.out.println("=====Completed....THANK YOU SO MUCH :)======");	
		
		
	}

}
