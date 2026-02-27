package com.forloopsprograms;

import java.util.Scanner;

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
		int rem = 0;
		while (n > 9) {
			int sum = 0;
			while (n > 0) {
				rem = n % 10;
				n = n / 10;
				sum = sum + rem;
			}
			n = sum;

		}
		if (n == 1) {
			System.out.println("magic number");
		} else {
			System.out.println("not a magic number");
		}
		sc.close();
	}
}
