package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class HashcodeMethod {

	public static void main(String[] args) {
		Collection<String> boys = new ArrayList<>();
		boys.add("Srikanth");
		boys.add("Srikanth");
		boys.add("suresh");

		System.out.println(boys.hashCode());
      
	}

}
