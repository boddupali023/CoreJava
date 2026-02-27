package com.forloopsprograms;

import java.util.Scanner;

public class PerfectNumberRange {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a value");
//		int n = sc.nextInt();

		for (int n = 1; n <= 10000; n++) {
			int sum = 0;
			for (int i = 1; i <= n / 2; i++) {
				if (n % i == 0) 
					sum = sum + i;
				
			}
			if (sum == n) {
				System.out.println(n);
			
				
				
			}
			 
		}
		
		//sc.close();
	}

}
