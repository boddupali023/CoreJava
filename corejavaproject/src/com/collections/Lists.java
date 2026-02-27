package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Lists {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(4);
		list.add(3);
		list.add(2);
		list.add(7);
		list.add(8);
		list.add(2);
		list.add(3);
		list.add(1);
		List<Integer> repeat = new ArrayList<>();
		for (int i = 0; i < list.size(); i++) {
			for (int j = i + 1; j < list.size(); j++) {
				if (list.get(i).equals(list.get(j))) {
					if(!repeat.contains(list.get(i))){
						repeat.add(list.get(i));	
					}
			
				}
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
			}

		}
		System.out.println(repeat);
		
		
		
		
		
		
		
		
		
		
		

	}

}
