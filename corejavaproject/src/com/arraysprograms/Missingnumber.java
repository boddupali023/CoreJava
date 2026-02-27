package com.arraysprograms;

public class Missingnumber {

	public static void main(String[] args) {
		int[] num = { 1, 3, 5, 7, 9 };
		for (int i = 0; i < num.length - 1; i++) {
			int firstnumber = num[i];
			int secondnumber = num[i + 1];
			for (int j = firstnumber + 1; j < secondnumber; j++) {
				System.out.println(j);
			}
		}
	}

}
