package com.oopsfourprincples;

class Vehicle {
	//concrete method or normal method and we wont ovveride the methods in the inheritance we write normal methods
	void start() {
		System.out.println("vehicle will start");
	}
}

class car extends Vehicle {
	//concrete method or normal method
	void kick() {
		System.out.println("kick the bike");
	}
}

class cycle extends Vehicle {
	//concrete method or normal method
	void ring() {
		System.out.println("ring the bell");
	}
}

public class Inheritance {
	public static void main(String[] args) {
		//inheritance lo manam only child object tho na create chestam Ala create chestena parent class chaild class rendu vastai
		car c = new car();
		c.start();
		c.kick();
//if one chaild class kanta akkuva chail lu unta daniki malli object create cheyali Anni unta anni chaild objects create cheyali create chesi we call bofre chails also
		cycle c1 = new cycle();
		c1.start();
		c1.ring();
	}

}
