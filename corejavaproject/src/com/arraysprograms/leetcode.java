package com.arraysprograms;

public class leetcode {

	public static void main(String[] args) {
		int[] arr = { 1, 8, 5, 7, 4, 9, 8, 7 };
		int ele = 0;
		int max = 0;
		int d = 0;
		int res = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = arr.length - 1; j > i; j--) {

				int c = j - i;
				ele = Math.min(arr[i], arr[j]);
				d = c * ele;

				if (ele > max) {
					max = ele;
				}
			}

		}
		System.out.println("Max :" + max);
	}

}
