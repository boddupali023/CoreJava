//Neon : input=9 -it will be square then 9 is 9*9=81 , when we add the both numbers then 81 can be add 8+1=9,

package com.forloopsprograms;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();

		int square = n * n;
		int sum = 0;
		int temp = square;
		for (; temp > 0;) {
			sum += temp % 10;//5
			temp = temp / 10;//2

		}
		if (sum == n) {
			System.out.println("is neon");
		} else {
			System.out.println("Not a neon");
		}

	}

}
