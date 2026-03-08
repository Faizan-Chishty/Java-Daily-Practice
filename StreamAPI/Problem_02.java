package com.StreamAPI;

import java.util.stream.Stream;

// Write a java program to get Emp Name and Emp age whose salary is greater than equal to 50000 using Stream API.

public class Problem_02 {
	public static void main(String[] args) {
		
		
		Employee e1 =new Employee("Faizan",23,1000000000);
		Employee e2 =new Employee("Ali",30,50000);
		Employee e3=new Employee("Umar",40,100000);
		Employee e4 =new Employee("Haidar",45,10000);
		Employee e5 =new Employee("Aman",23,1000);
		
		Stream.of(e1,e2,e3,e4,e5).filter(emp-> emp.salary >= 50000)
		.map(emp -> emp.name+"-"+emp.age)
		.forEach(emp ->System.out.println(emp));
		  
	}
	

}



class Employee {
	
	String name;
	int age ;
	double salary;
	
	Employee(String name,int age,double salary){
		this.name=name;
		this.age=age;
		this.salary=salary;
	}
	
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}
	
	
}