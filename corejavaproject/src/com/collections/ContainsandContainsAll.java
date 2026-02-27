package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class ContainsandContainsAll {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("Srikanth");
		boys.add("Srikanth");
		boys.add("suresh");

		System.out.println(boys);

		Collection<String> girls = new ArrayList<>();
		girls.add("vilekya");
		girls.add("chinni");
		girls.add("swapna");

		System.out.println(girls);
		Collection<String> Students = new ArrayList<>();
		Students.addAll(boys);
		Students.addAll(girls);
		System.out.println(Students);

// contains() method
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		String name = sc.next();
		if (boys.contains(name)) {
			System.out.println("yes, it isavailable");
		} else {
			System.out.println("no, it not available in the list");
		}
//containsAll()	method

		if (Students.containsAll(girls)) {
			System.out.println("yes the mentioned collection is available");
		} else {
			System.out.println("no the mentioned collection is not available");
		}

	}

}
