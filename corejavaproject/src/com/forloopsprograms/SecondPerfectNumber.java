package com.forloopsprograms;

import java.util.Scanner;

public class SecondPerfectNumber {

	public static void main(String[] args) {
	
		int count = 0;
		
		for(int j=1;j<=10000;j++) {
			int sum = 0;
		for (int i = 1; i <= j/ 2; i++) {
			if (j % i == 0) {
				sum = sum + i;
			}
		}
		if (sum == j) {
			 System.out.println("perfect number:"+j);
			count++;
			if (count == 2) {
				System.out.println("2nd perfect number" + j);
			}
		

		}
		}
		

	}
}