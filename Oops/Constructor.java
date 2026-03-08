package com.Oops;
// Costructor is special method in java they must be same as class name
// ex : Constructor(){   }
// The main purpose of creating contructor is initialize the object
// Every java class has a deafault constructor
// A constructor is automatically called at the time of object creation 
// A constrctor never a conatain any return type including void also.
// Syntax : 
// public class Demo{
// Demo(){
// .....
// }
// }
public class Constructor {
	 int a ; String name;   boolean b;
	public Constructor(){
		a=10;
		name="Faizan";
		b=false;
	}
	void Disp() {
		System.out.println(a+name+b);
	}
	
}
class Print{
	public static void main(String[] args) {
		Constructor faizan = new Constructor();
		faizan.Disp();
	}

}
