package com.arraysprograms;

public class leadersofarray {

	public static void main(String[] args) {
		int num[] = { 1, 16, 14, 15, 4 };
		int leader = num[num.length - 1];
		System.out.println(num[num.length - 1]);
		for (int i = num.length - 1; i > 0; i--) {
			if (num[i] > leader) {
				leader = num[i];
				System.out.println(leader);

			}

		}
	}

}
