package com.forloopsprograms;

import java.util.Scanner;

public class MaximumNumberPrint {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
		int max = 0;
		int rem = 0;
		for (; n > 0;) {
			rem = n % 10;

			if (max < rem) {
				max = rem;
			}
			n = n / 10;
		}

		System.out.println("maximum number:" + max);

	}
}
