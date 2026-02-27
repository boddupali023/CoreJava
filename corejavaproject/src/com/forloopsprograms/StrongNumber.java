package com.forloopsprograms;

import java.util.Scanner;

public class StrongNumber {
	
	static int fact(int n) {
		int fact = 1;
		for (int i = 1; i <= n; i++) {
				fact=fact*i;			
		}
		return fact;		
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value");
		int n = sc.nextInt();
	
		int temp=n;
		int sum = 0;
		//int rem = 0;

		while(n>0) {
			int rem =n % 10;
			sum+=fact(rem);
			n = n / 10;
		}			
			if (sum == temp) {
				System.out.println("Strong number");
			} else {
				System.out.println("Not a strong number");
			}

		}
	}

