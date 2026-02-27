package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class EqualsMethod {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("Srikanth");
		boys.add("Srikanth");
		boys.add("suresh");

		Collection<String> girls = new ArrayList<>();
		girls.add("vilekya");
		girls.add("chinni");
		girls.add("swapna");
//equals method()
		System.out.println((boys.equals(girls)));

	}
}
