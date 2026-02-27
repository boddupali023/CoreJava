package com.oopsfourprincples;

class Parent {
	void house() {
		System.out.println("parent house will get");
	}
}

class chaild extends Parent {
	void bike() {
		System.out.println("bike will get from parent ");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		chaild c = new chaild();
		c.house();
		c.bike();

	}

}
