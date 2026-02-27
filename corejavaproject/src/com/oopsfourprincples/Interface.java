package com.oopsfourprincples;

//in the interface we cant use concrete method or normal methods then we create normal methods by using the private,default,final

interface Animal {
	 // rule
	void bark();
	}


//implemented class
class dog implements Animal {
	public void bark() {
		System.out.println("dog was barking");
	}
}

public class Interface {

	public static void main(String[] args) {
		Animal a = new dog();
		a.bark();
	}

}
