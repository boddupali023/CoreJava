package com.forloopsprograms;

import java.util.Scanner;

public class HappyNumberuUsingMethods {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
	
		int temp = n;
		while (n != 1 && n != 4) {
			int sum = 0;
			while (n > 0) {
				int rem = n % 10;
				sum += rem * rem;
				n = n / 10;
			}
			n=sum;
		}
		
		
		if (n == 1) {
			System.out.println("Happy number");
		} else {
			System.out.println("Not a happy number");
		}
		sc.close();
	}
}
