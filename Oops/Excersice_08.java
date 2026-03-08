package com.Oops;

public class Excersice_08 {
	void Print(Faizan fz) {
		System.out.println(fz.age);
		System.out.println(fz.howWasFaizan);
		System.out.println(fz.kismat);
		System.out.println(fz.luck);
		System.out.println(fz.mind);
		System.out.println(fz.name);

	}

	public static void main(String[] args) {
		Excersice_08 ex = new Excersice_08();
		Faizan fz = new Faizan();
		ex.Print(fz);
	}

}

class Faizan {
	String name = "Faizan";
	String mind = "Chutiya";
	String kismat = "Gandu";
	String luck = "GanduLuck";
	int age = 22;
	String howWasFaizan = "Chutiya no 1";
}

//}
//	Men getMen() {
//		Men getMen = new Men();
//		getMen.age = 10;
//		getMen.designation = "JavaFullStackDeveloper";
//		getMen.id = 1;
//		getMen.name = "Faizan";
//		return getMen;
//
//	}
//	public static void main(String[] args) {
//		Excersice_08 ex= new Excersice_08();
//		Men getMen=ex.getMen();
//		System.out.println(getMen.age+" "+getMen.designation+" "+getMen.id+" "+getMen.name);
//	}
//}
//
//class Men {
//	int age;
//	String name;
//	int id;
//	String designation;
//}
