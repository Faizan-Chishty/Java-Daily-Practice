package com.Oops;

// Encapsulation is nothing but combine our methods & varibles as a single unit 

// the best example of enacapsulation is a java class
// Encapsulation is used to hiding the data for security purpose
// We can achieve encapsulation using classes
// Advantage: of encapsulation is hiding the data
// Disadvantge of encapsulation is we does not happen code reusabilty
// To overcome from this disadvantage that's time seters and geters cames to the picture
// seters and geters are used to access the data and provide them.

class Encapsulation_01 {

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getPhno() {
		return phno;
	}

	public void setPhno(long phno) {
		this.phno = phno;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	private String name;
	private int age;
	private long phno;
	private int id;
	private char gender;

	public static void main(String[] args) {
		Encapsulation_01 enc = new Encapsulation_01();
		enc.setAge(10);
		enc.setGender('M');
		enc.setId(40);
		enc.setName("Faizan");
		enc.setPhno(848401655);

		int age = enc.getAge();
		char gender = enc.getGender();
		int id = enc.getId();
		String name = enc.getName();
		long phno = enc.getPhno();

		System.out.println(age + " " + gender + " " + id + " " + name + " " + phno);

	}
}
