package com.Oops;

public class Inheritence_02 extends Inheritence_01 {

	int rank;

	public static void main(String[] args) {
		Inheritence_02 inh = new Inheritence_02();
		inh.fees = 12;
		inh.surname = "Faizan";
		inh.rank = 383;
		System.out.println(inh.fees + " " + inh.surname + " " + inh.rank);

	}
}