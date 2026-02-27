package com.oopsfourprincples;
//first check the inheritance before seing this code this same like inheritance code lo unna process a danilo chusi nerchukovali thery a code lo undhi 
class parent1 {
	void house() {
		System.out.println("land property");
	}
}

class doughter extends parent1 {
	void land() {
		System.out.println("get the land from parent");
	}
}

class son extends parent1 {
	void bike() {
		System.out.println("get the bike");
	}
}

public class hierachleInheritance {

	public static void main(String[] args) {
		doughter d = new doughter();
		d.house();
		d.land();

		son s = new son();
		s.house();
		s.bike();
	}

}
