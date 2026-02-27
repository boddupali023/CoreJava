package com.oopsfourprincples;

//Abstract class
abstract class vehicle {
	// abstract method (no body)
	abstract void start();

	// concrete method or normal method (with body). this is optional we can write
	// or else not can do write
	void stop() {
		System.out.println("stop  the vehicle");
	}
}

// Child class
class bike extends vehicle {
	@Override // or implement the parent class
	void start() {
		System.out.println("start the vehicle");
	}
}

public class Abstract {

	public static void main(String[] args) {
		vehicle v = new bike();
		v.start(); // calling the start method
		v.stop(); // calling the stop method
	}

}
