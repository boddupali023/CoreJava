package com.collections;

import java.util.HashMap;
import java.util.Scanner;

public class HashmapOccurence {

	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the sentence");
		String s = sc.nextLine();
		String[] s1 = s.split(" ");
		for (String str : s1) {
			if (map.containsKey(str)) {
				map.put(str, map.get(str) + 1);
			} else {
				map.put(str, 1);
			}
  
			
		}
		System.out.println(map);


	}
	

}
