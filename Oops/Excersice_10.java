package com.Oops;

public class Excersice_10 {
	public static void main(String[] args) {
		Excersice_10 ex = new Excersice_10();
		Excersice_10 uni = ex.uni(101);
		System.out.println(uni.id+" "+uni.uniName);

	}

	String uniName;
	int id;

	Excersice_10 uni(int id) {
		Excersice_10 uni = new Excersice_10();
		if (id == 101) {
			uni.id = 101;
			uni.uniName = "Oxford";
		} else if (id == 102) {
			uni.id = 102;
			uni.uniName = "Standford";
		}

		return uni;

	}
}
