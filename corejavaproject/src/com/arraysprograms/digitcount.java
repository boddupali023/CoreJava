package com.arraysprograms;

public class digitcount {

	public static void main(String[] args) {
		int num[] = { 133, 231, 153, 193 };
		int temp = 3;
		int count = 0;
		for (int i = 0; i < num.length; i++) {
			while (num[i] > 0) {
				int rem = num[i] % 10;
				if (rem == temp) {
					count++;
				}
				num[i] = num[i] / 10;
			}
		}

		System.out.println(count);
	}
}
