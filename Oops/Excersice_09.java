package com.Oops;

public class Excersice_09 {
	CricketPlayer cr(int id) {
		CricketPlayer cr = new CricketPlayer();
		if (id == 18) {
			cr.age = 21;
			cr.id = 18;
			cr.name = "Kohli";

		} else if (id == 7) {
			cr.age = 45;
			cr.id = 7;
			cr.name = "Dhoni";
		} else if (id == 45) {
			cr.age = 40;
			cr.id = 45;
			cr.name = "Rohit Sharma";
		}
		return cr;

	}

	public static void main(String[] args) {
		Excersice_09 ex = new Excersice_09();
		CricketPlayer cr = ex.cr(45);
		System.out.println("Age=" + cr.age + " " + "id=" + cr.id + " " + "Name=" + cr.name);
	}

}

class CricketPlayer {
	int id;
	String name;
	int age;
}
