package com.collections;

import java.util.HashMap;
import java.util.Scanner;

public class Hashmapduplicate {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String s = sc.next();
		//String[] s1 = s.toCharArray();
		HashMap<Character, Integer> map = new HashMap<>();
		for (Character str : s.toCharArray()) {
			if (map.containsKey(str)) {
				map.put(str, map.get(str) + 1);
			} else {
				map.put(str, 1);
			}
		}
		System.out.println(map);
	}

}
