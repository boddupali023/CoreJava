package com.forloopsprograms;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
		int temp = n;
		int sum = 0;
		int r = 0;
		for (; temp != 0;) {
			r = temp % 10; //ex: n=153 remove first two numbers and give the last number is= 3 given
			sum = sum + r * r * r;
			temp = temp/ 10; //n= 153 remove last element and give the remaing number is=15 given

		}
		if (sum==n) {
			System.out.println("Armstrong number");
		} else {
			System.out.println("not a Armstrong number");
		}
		sc.close();
	}

}
