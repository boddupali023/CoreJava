package com.collections;

import java.util.ArrayList;
import java.util.Collection;
public class addmethodusingwithoutusinggenric {
//without using generic type
	public static void main(String[] args) {
    Collection c= new ArrayList(3);
    c.add(101);
    c.add(102);
    c.add(103);
    c.add(104);
    c.add(105);
    c.add("srikanth");
    c.add("null");
    c.add("null");
    System.out.println(c);
    
	}

}
