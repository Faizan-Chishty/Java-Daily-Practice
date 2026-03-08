package com.Oops;  

          // Class & Objects

public class Excersice_05 {

	public static void main(String[] args) {
		Excersice_05 ex = new Excersice_05();
		Player p = new Player();
		ex.print(p);

	}

	void print(Player p) {
		System.out.println(p.age);
		System.out.println(p.id);
		System.out.println(p.Name);
	}

}

class Player {
	int id = 21;
	String Name = "Faizan";
	int age = 22;
}
