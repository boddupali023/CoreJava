package com.oopsfourprincples;

class grandparent {
	void land() {
		System.out.println("get the land from grandparent");
	}
}

class parent extends grandparent {
	void house() {
		System.out.println("get the house from parent");
	}
}

class chaild1 extends parent {
	void bike() {
		System.out.println("get the byck from chaild");
	}
}

public class MultilevelInheritance {
	public static void main(String[] args) {
		chaild1 c = new chaild1();
		c.land();
		c.house();
		c.bike();

	}

}
