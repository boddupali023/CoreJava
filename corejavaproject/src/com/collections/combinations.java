package com.collections;

import java.util.ArrayList;
import java.util.List;

public class combinations {
	//combinations must equal to target
	//the target is 11 each combination must be equal to the target
	//ex:(2,9)=11

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7,8,9};
		int sum;
		
		//System.out.println(list);
		List<List<Integer>> result = new ArrayList();
		int target = 11;
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				sum = arr[i] + arr[j];
				if (sum == target) {
					List<Integer> pair = new ArrayList();
					pair.add(arr[i]);
					pair.add(arr[j]);
					result.add(pair);
				}
			}
			
		}
		System.out.println(result);
	}
}
