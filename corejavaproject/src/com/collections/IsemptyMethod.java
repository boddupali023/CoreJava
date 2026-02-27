package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class IsemptyMethod {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();

		System.out.println(boys.isEmpty());
	
		boys.add("Srikanth");
		boys.add("Srikanth");
		boys.add("suresh");

		System.out.println(boys);

		Collection<String> girls = new ArrayList<>();
		girls.add("vilekya");
		girls.add("chinni");
		girls.add("swapna");

		System.out.println(girls);
	}

}
