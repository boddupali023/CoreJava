package com.forloopsprograms;

import java.util.Scanner;

public class PolindromeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		int temp = n;
		int rev = 0;
		
		while (temp!=0) {
			int rem = temp % 10;
			rev = rev * 10 + rem;
			temp = temp / 10;

		}
		if (rev == n) {
			System.out.println("It is a palandrom:");
		} else {
			System.out.println("it is not a palandrom");
		}

	}
}
