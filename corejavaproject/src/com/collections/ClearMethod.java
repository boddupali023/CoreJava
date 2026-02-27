package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class ClearMethod {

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
		  Students .addAll(girls);
		
		//clear method
		girls.clear();
		System.out.println(girls);

		boys.clear();
		System.out.println(boys);
		
		
		System.out.println(Students);
	}

}
