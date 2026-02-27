package com.arraysprograms;

import java.util.Scanner;

public class replaceprimenumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
		int count = 0;
		for (int i = 1; i < n; i++) {
			for (int j = i; j < n; j++) {

			}
			if (n % i == 0) {
				count++;
			}
		}
		if (count == n) {

		}
	}
}
