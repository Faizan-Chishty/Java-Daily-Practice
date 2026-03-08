package com.Collections;





public class Student implements Comparable<Student> {
	
	int id;
	String name;
	int rank;
	
	
	public Student(int id,String name,int rank) {
		this.id=id;
		this.name=name;
		this.rank=rank;
	}


	@Override
	public int compareTo(Student std) {
		//return this.id-std.id;  // comparing by id
		//return this.name.compareTo(std.name); // comparing by name
		return this.rank - std.rank; // comparing by rank 
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", rank=" + rank + "]";
	}


	
	
	
}
