package com.arraysprograms;

public class LleftRightRotating {

	public static void main(String[] args) {
		int[] num = { 1, 2, 3, 4, 5 };
		for (int i = 0; i < num.length; i++) {
			int first = num[0];

			int second = num[1];
			for (int j = i; j < num.length - 1; j++) {
				num[j] = num[i + 1];
			}
			num[num.length - 1] = first;
			System.out.println(first);
		}
	}
}
