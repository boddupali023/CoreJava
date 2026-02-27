package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class addmethodusinggenricmethod {

	public static void main(String[] args) {
  //using Integer
		/*
		 * Collection<Integer> c= new ArrayList<>(3); 
		 * c.add(101); 
		 * c.add(102);
		 * c.add(103);
		 *  c.add(104); 
		 *  c.add(105); 
		 *  System.out.println(c) ;
		 */
  
  //using string
		Collection<String> c = new ArrayList<>();
		c.add("Srikanth");
		c.add("vishwanath");
		c.add("ghjj");
		c.add("gjuio");
		System.out.println(c);
		
 
  
		
	}
}