package com.forloopsprograms;

import java.util.Scanner;

public class EvenOddProgramWithSkippingNextNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int ecount = 0;
		System.out.println("Enter a value");
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			if (i % 2 == 0) {
				ecount++;
				if (ecount % 2 != 0) {
					System.out.println("even numbers" + i);
				}
			}

			
		}
     sc.nextInt();
	}

}
